package Queue;

import Stack.Picture;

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
        
        public int anzhalWartende(){
            int warten = 0;
            QueueNode jetzt = Head;
            while (jetzt != null){
                warten++;
                jetzt = jetzt.next;
            }
            return warten;
        }
        public void alleAusgeben(){
            int i = anzhalWartende();
            for (int j = 0; j < i; j++){
                Contenttype content = this.front();
                System.out.println(content);
                this.dequeue();
                this.enqueue(content);
        }
        }    
        public void Kundeverlässt(){
            int i = anzhalWartende();
            for (int j = 0; j < i; j++){
                Contenttype content = this.front();
                System.out.println(content);
                this.dequeue();
                this.enqueue(content);
        }
        }   
    }

    

