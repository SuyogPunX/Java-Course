package DSA;

public class singlylinkedlist {
   private static ListNode head;
      private static class ListNode {
           private int data;  //can be a generic type
           private ListNode next; //Reference to the next listnode in the list
   
           public ListNode(int data){
           this.data=data;
           this.next=null;
            }

    }
       
    public void display(ListNode head){
       ListNode current=head;
       while(current!=null){
        System.out.print(current.data+"-->");
        current=current.next;
       }
       System.out.println("null");
    }

    public int count(){
        if(head==null){
            return 0;
        }
        int count=0;
        ListNode current=head;
        while (current!=null) {
            count++;
            current=current.next; 
        }
        return count;
    }

    //inserting node in beginning
    public void insertFirst(int value){
          ListNode newNode=new ListNode(value);
          newNode.next=head;
          head=newNode;
    }

    //insert last
    public void insertLast(int value){
          ListNode newNode=new ListNode(value);
          if(head==null){
              head=newNode;
              return;
          }
          ListNode current=head;
          while(current.next!=null){
              current=current.next;
          }
          current.next=newNode;
    }

    //insert in between
    public void insert(int position,int value){
          ListNode Node=new ListNode(value);

          if(position==1){
              Node.next=head;
              head=Node;
          }

          else{
              ListNode previous=head;
              int count=1;
              while(count<position-1){
                  previous=previous.next;
                  count++;
              }
              ListNode current=previous.next;
              Node.next=current;
              previous.next=Node;

          }
    }

    public  ListNode deletefirst(){
          if(head==null){
              return null;
          }
          ListNode temp=head;
          head=head.next;
          temp.next=null;
          return temp;
    }

    public  ListNode deletelast(){
          if (head==null|| head.next==null){
              return head;
          }
          else{
              ListNode previous=null;
              ListNode current=head;
              while(current.next!=null){previous=current;
                current=current.next;}
                previous.next=null;
                return current;}
    }

    public  void deleteNode(int position) {
        int count = 1;
        if (position == 1) {
            head = head.next;
        } else {
            ListNode previous = head;
            while (count < position - 1) {
                previous = previous.next;
                count++;
            }
            ListNode current = previous.next;
            previous.next = current.next;
        }
    }

    //searching key in a sll
    public boolean find(ListNode head,int searchkey){
          if(head==null){
              return false;
          }
          else {
              ListNode current=head;
              while(current!=null){
                  if(current.data==searchkey){
                      return true;
                  }
                  current=current.next;
              }
          }
          return false;
    }

    public ListNode reverse(ListNode head){
          if (head==null){
              return head;
          }
          ListNode current=head;
          ListNode prev=null;
          ListNode next=null;
          while(current!=null){
              next=current.next;
              current.next=prev;
              prev=current;
              current=next;
          }
          return prev;
    }

    //get n node from last
    public ListNode nthnodefromlast (int n){
          if(head==null){
              return null;
          }
          if(n<=0){
              throw new IllegalArgumentException("invalid n"+n);
          }
          ListNode mainptr=head;
          ListNode refptr=head;
          int count=0;
          while(count<n){
              if(refptr==null){
                  throw new IllegalArgumentException(n+"is greater than the no of nodes in list");
              }
              refptr=refptr.next;
              count++;
          }
          while(refptr!=null){
              refptr=refptr.next;
              mainptr=mainptr.next;
          }
          return mainptr;


    }

    //get n th node
    public ListNode nthnode(int n){
        ListNode mainptr=head;
        int count=0;
        while(count<n-1){
            mainptr=mainptr.next;
            count++;
        }
        return mainptr;


    }

    public void  removeDuplicate() {
        ListNode current=head;
        while(current!=null && current.next!=null){
            if(current.data==current.next.data){
                current.next=current.next.next;
            }
            else{
                current=current.next;
            }
        }
    }

    public ListNode insertSortList(int data) {
          ListNode newNode=new ListNode(data);
          ListNode current=head;
          ListNode temp=null;

          if(current==null){
              return newNode;
          }
          while(current!=null && current.data< newNode.data){
              temp=current;
              current=current.next;
          }
          newNode.next=current;
          temp.next=newNode;
          return head;
    }

    public void deleteValue(int key) {
          ListNode current=head;
          ListNode temp=null;

          if(current==null && current.data==key){
              head=current.next;
          }

          while(current!=null && current.data!=key){
              temp=current;
              current=current.next;
          }

          if(current==null){
              return;
          }
          temp.next=current.next;

    }

    public boolean containsloop(){
          ListNode fasptr=head;
          ListNode sloptr=head;

          while(fasptr!=null && fasptr.next!=null){
              fasptr=fasptr.next.next;
              sloptr=sloptr.next;
              if(fasptr==sloptr){
                  return true;
              }

          }
        return false;
    }

    public ListNode startNodeloop(){
        ListNode fasptr=head;
        ListNode sloptr=head;

        while(fasptr!=null && fasptr.next!=null){
            fasptr=fasptr.next.next;
            sloptr=sloptr.next;
            if(fasptr==sloptr){
                return getStartingNode(sloptr);
            }

        }
        return null;
    }

    private ListNode getStartingNode(ListNode sloptr) {
        ListNode current=head;
        while(current!=sloptr){
            current=current.next;
            sloptr=sloptr.next;
        }
        return current; //starting of loop
    }

    public void  rempvelpp(){
        ListNode fasptr=head;
        ListNode sloptr=head;

        while(fasptr!=null && fasptr.next!=null){
            fasptr=fasptr.next.next;
            sloptr=sloptr.next;
            if(fasptr==sloptr){
                removeloop(sloptr);
                return;

            }

        }

    }

    private void removeloop(ListNode sloptr) {
        ListNode current=head;
        while(current.next!=sloptr.next){
            current=current.next;
            sloptr=sloptr.next;
        }
        sloptr.next=null;

    }


    public  void createAloopLinkedList(){
          ListNode first=new ListNode(1);
          ListNode second=new ListNode(2);
          ListNode third=new ListNode(3);
          ListNode fourth=new ListNode(4);
          ListNode fifth=new ListNode(5);
          ListNode sixth=new ListNode(6);

          head=first;
          first.next=second;
          second.next=third;
          third.next=fourth;
          fourth.next=fifth;
          fifth.next=sixth;
          sixth.next=third;

    }

    public  ListNode formergeLinkedList(){
        ListNode first=new ListNode(1);
        ListNode second=new ListNode(4);
        ListNode third=new ListNode(8);



        first.next=second;
        second.next=third;
        return first;

    }

    public ListNode merge(ListNode a,ListNode b){
          ListNode dummy=new ListNode(0);
          ListNode tail=dummy;
          while (a!=null && b!=null){
              if(a.data<b.data){
                  tail.next=a;
                  a=a.next;
              }
              else{
                  tail.next=b;
                  b=b.next;
              }
              tail=tail.next;
          }
        if(a==null){
            tail.next=b;
        }
        else {
            tail.next=a;
        }

        return dummy.next;
    }

    ListNode add(ListNode a,ListNode b){
          ListNode dummy=new ListNode(0);
          ListNode tail=dummy;
          int carry=0;
          while (a!=null || b!=null){
              int x=(a!=null)?a.data:0;
              int y=(b!=null)?b.data:0;
              int sum=carry+x+y;
              carry=sum/10;
              tail.next=new ListNode(sum%10);
              tail=tail.next;
              if(a!=null) a=a.next;
              if(b!=null) b=b.next;
          }
          if(carry>0){
              tail.next=new ListNode(carry);
          }
          return dummy.next;
      }











    public static void main (String[] args) {
        singlylinkedlist sll=new singlylinkedlist();
//        sll.head=new ListNode(10);
//        ListNode second=new ListNode(1);
//        ListNode third=new ListNode(8);
//        ListNode fourth=new ListNode(11);
//
//        //now connect them together
//        sll.head.next=second; //10->1
//        second.next=third;
//        third.next=fourth;  //10->1->-8->11->null
//        sll.display(head);
//        System.out.println("length is "+sll.count());

//        sll.insertFirst(6);
//        sll.insertFirst(4);
//        sll.insertFirst(5);
//        sll.display(head);

//          sll.insertLast(9);
//          sll.insertLast(11);
//          sll.display(head .);

//          sll.insert(3,12);
//          sll.insert(6,19);
       //   sll.display(head);
//          sll.deleteNode(3);
//          sll.display();
//          sll.deletefirst();
//          sll.display();
//          sll.deletelast();
//          sll.display();

//            if(sll.find(head, 12)){
//                System.out.println("key found");
//            }
//            else{
//                System.out.println("key not found");
//            }

//            ListNode reverseListHead=sll.reverse(head);
//            sll.display(reverseListHead);

//            ListNode nth=sll.nthnodefromlast(2);
//             System.out.println("nth element is "+nth.data);
//            ListNode nth1=sll.nthnode(3);
//            System.out.println("nth element is "+nth1.data);

            //sll.removeDuplicate()


        //for sorted list
        sll.head=new ListNode(3);
        ListNode second=new ListNode(5);
        ListNode third=new ListNode(8);
        ListNode fourth=new ListNode(14);

        //now connect them together
        sll.head.next=second; //10->1
        second.next=third;
        third.next=fourth;  //10->1->-8->11->null
     //   sll.insertSortList(11);
      //  sll.deleteValue(8);
        sll.display(head);
        System.out.println("length is "+sll.count());
        ListNode b=sll.formergeLinkedList();
        ListNode a=sll.head;
        sll.display(b);
        ListNode merge=sll.merge(a,b);
        sll.display(merge);

        ListNode c = new ListNode(2);
        c.next = new ListNode(4);
        c.next.next = new ListNode(3); // 342


        ListNode d= new ListNode(5);
        d.next = new ListNode(6);
        d.next.next = new ListNode(4); // 465


        ListNode result=sll.add(c,d);
        sll.display(result);













    
    }
}

