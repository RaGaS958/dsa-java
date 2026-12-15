import java.util.*;

public class leetcode_hard {

    public static void main(String[] args) {

 //----------------------------------------------------------------------------------------
//  // question:-https://leetcode.com/problems/longest-valid-parentheses/description/
//  String s="";
//  int length=0;
//   Stack<Character> valid=new Stack<>();
//   for(int i=0;i<s.length();i++)
//   {
//       valid.add(s.charAt(i));
//
//   }
//   while(!valid.isEmpty())
//   {
//       char top=valid.pop();
//       if(!valid.isEmpty())
//       {
//           if(valid.peek()=='(')
//           {
//               length+=2;
//               valid.pop();
//
//           }
//
//       }
//   }
//        System.out.println("Max parenthesis length :- "+length);
//----------------------------------------------------------------------------------------
//// question :-https://leetcode.com/problems/sliding-window-maximum/description/
//
// int arr[] ={1,3,-1,-3,5,3,6,7};
// int k=3;
//Stack<Integer> sliding_window=new Stack<>();
//Stack<Integer> history =new Stack<>();
//
// ArrayList<Integer> max_window_element=new ArrayList<>();
// for(int i= arr.length-1;i>-1;i--)
// {
//     sliding_window.add(arr[i]);
// }
//
// while(!sliding_window.isEmpty())
// {
//     int max=0;
//     if(k < sliding_window.size())
//     {
//         for(int i=0;i<k;i++)
//         {
//             if(sliding_window.peek()>max)
//             {
//                 max=sliding_window.peek();
//
//             }
//             history.add(sliding_window.pop());
//         }
//         max_window_element.add(max);
//         for(int i=0;i<k-1;i++)
//         {
//             sliding_window.add(history.pop());
//         }
//         history.pop();
//
//     }
//     else
//     {
//         int size= sliding_window.size();
//         for(int i=0;i< size;i++)
//         {
//             if(sliding_window.peek()>max)
//             {
//                 max=sliding_window.peek();
//             }
//             sliding_window.pop();
//
//         }
//         max_window_element.add(max);
//     }
// }
//        System.out.println("max sliding window result :- "+max_window_element);



//----------------------------------------------------------------------------------------
//question:-https://www.geeksforgeeks.org/problems/card-rotation5834/1
// int n=4;
//
// ArrayList<Integer> result=new ArrayList<>();
// Deque<Integer> intial_arrangement =new LinkedList<>();
// for(int i=1;i<=n;i++)
// {
//     intial_arrangement.add(i);
// }
// int k=1;
// int temp=0;
// while(intial_arrangement.size()!=1)
// {
//     for(int i=0;i<k;i++)
//     {
//
//         intial_arrangement.add(intial_arrangement.remove());
//     }
// }
//


// ----------------------------------------------------------------------------------------
// questions:-https://www.geeksforgeeks.org/dsa/minimum-steps-reach-target-knight/

//  int n=3;
//  int start[]={3,3};
//  int end[]={1,2};
//
// // top=-1;
// // bottom=n;
// // right=n;
// // left=-1;
//  Stack<int[]> moveSets=new Stack<>();
//  moveSets.add(start);
//  Boolean check=true;
//  while(true)
//{
//    int move[]=moveSets.peek();
//    int [] LeftBottom;
//    int [] BottomLeft;
//    int [] BottomRight;
//    int [] LeftRight;
//    int [] TopLeft;
//    int [] LeftTop;
//    int [] TopRight;
//    int [] RightTop;
//    if(end[0]>=moveSets.peek()[0])
//    {
//        if(end[1]<=moveSets.peek()[1])
//        {
//            BottomLeft={move[0]+2,move[1]-1};
//            LeftBottom={move[0]+1,move[1]-2};
//        }
//        else
//        {
//            BottomRight={move[0]+2,move[1]+1};
//            LeftRight={move[0]+1,move[1]+2};
//        }
//    }
//    else
//    {
//        if(end[1]<=moveSets.peek()[1])
//        {
//                  TopLeft={move[0]-2,move[1]-1};
//                  LeftTop={move[0]-1,move[1]-2};
//        }
//        else
//
//        {
//             TopRight={move[0]-2,move[1]+1};
//             RightTop={move[0]-1,move[1]+2};
//        }
//    }
//
//
//
//
//
//
// }
//
//


// ----------------------------------------------------------------------------------------
// ----------------------------------------------------------------------------------------
// ----------------------------------------------------------------------------------------
// ----------------------------------------------------------------------------------------


    }
}
