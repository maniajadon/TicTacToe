package Queue;

public class Queue<Contenttype> {
    
    public class QueueNode {
        public Contenttype content;
        public QueueNode next;
        
        private QueueNode(Contenttype content){
            this.content = content;
            this.next = null;
        } 
    }
        private QueueNode Head;
        private QueueNode Tail;

        public Queue(){
            Head = null;
            Tail = null;
        }

        public boolean isEmpty(){
            return (Head == null);
        }   
        public void enqueue(Contenttype pcontent){
            QueueNode node = new QueueNode(pcontent);
            if (this.isEmpty()){
                Head = node;
                Tail = node;
            }
            else {
                Tail.next = node;
                Tail = node;
            }
        }
        public void dequeue(){
                if (!this.isEmpty()){
                    Head = Head.next;   
                }
                else {
                    System.out.println("Queue is empty");
                }
        }
        public Contenttype front(){
            if (!this.isEmpty()){
                return Head.content;    
            }
            else {
                return null;
            }
        }            
    }

    

