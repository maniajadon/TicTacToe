package Stack;

public class Stack<ContentType> {
    
    private class StackNode{
        private ContentType content;
        private StackNode nextNode;
       
        private StackNode(ContentType content){
            this.content = content;
            nextNode = null;
        }
    
        public void setNextNode(StackNode pnext){
            nextNode = pnext;        
        } 
        public StackNode getNext(){
            return this.nextNode;

        }
        public ContentType getContent(){
            return this.content;
        } 
    }
        private StackNode head;

        public Stack(){
            head = null;
        }

        public boolean isEmpty(){
            return (head == null);
        }

        public void push(ContentType pcontent){
            StackNode node = new StackNode(pcontent);
            node.setNextNode(head);
            head = node;   
        }

        public ContentType top(){
            if (!this.isEmpty()){
                return head.getContent();
            }
            else {
                return null;
            }
        }

            public void pop(){
                if (!this.isEmpty()){      
                    head = head.getNext();
                }
                else {
                    System.out.println("Stack is empty");
                    
                }

        
        
    } 
}



