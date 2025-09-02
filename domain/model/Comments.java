package domain.model;

public class Comments {
   private int postId;
   private int Id;
   private String nome;
   private String email;
   private String body;
   
   public int getPostId() {
    return postId;
   }
   public void setPostId(int postId) {
    this.postId = postId;
   }
   public int getId() {
    return Id;
   }
   public void setId(int id) {
    Id = id;
   }
   public String getNome() {
    return nome;
   }
   public void setNome(String nome) {
    this.nome = nome;
   }
   public String getEmail() {
    return email;
   }
   public void setEmail(String email) {
    this.email = email;
   }
   public String getBody() {
    return body;
   }
   public void setBody(String body) {
    this.body = body;
   }

}