import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.FindIterable;
import org.bson.Document;
import java.util.*;

public class AssignmentService {

    MongoDatabase db = MongoDBConnection.getDatabase();
    MongoCollection<Document> assignmentCollection = db.getCollection("Assignments");

    public void addAssignment(Assignment a) {
        Document doc = new Document("assignmentId", a.assignmentId)
                .append("title", a.title)
                .append("description", a.description)
                .append("submittedBy", a.submittedBy)
                .append("priority", a.priority)
                .append("status", a.status);
        assignmentCollection.insertOne(doc);
    }

    public List<Assignment> getAllAssignments() {
        List<Assignment> assignments = new ArrayList<>();
        FindIterable<Document> docs = assignmentCollection.find();
        for (Document d : docs) {
            assignments.add(new Assignment(
                    d.getString("assignmentId"),
                    d.getString("title"),
                    d.getString("description"),
                    d.getString("submittedBy"),
                    d.getInteger("priority"),
                    d.getString("status")
            ));
        }
        return assignments;
    }

    public void updateAssignment(String id, int newPriority, String newStatus) {
        assignmentCollection.updateOne(
                new Document("assignmentId", id),
                new Document("$set", new Document("priority", newPriority)
                        .append("status", newStatus))
        );
    }

    public void deleteAssignment(String id) {
        assignmentCollection.deleteOne(new Document("assignmentId", id));
    }

    public List<Assignment> getTopAssignments(int topN) {
        List<Assignment> all = getAllAssignments();
        PriorityQueue<Assignment> pq = new PriorityQueue<>((a, b) -> b.priority - a.priority);
        pq.addAll(all);
        List<Assignment> top = new ArrayList<>();
        for (int i = 0; i < topN && !pq.isEmpty(); i++) {
            top.add(pq.poll());
        }
        return top;
    }
}
