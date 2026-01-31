package dao;
import model.Comment;
import java.util.List;
public interface CommentDAO {
	boolean addComment(int postId,int userId,String text);

}
