import java.util.*;

//================== MEDIA CONTENT ==================

class MediaContent {

  String contentId;
  String title;
  String genre;
  int releaseYear;
  double rating;

  String userId;
  String subscription;
  String viewingHistory;

  MediaContent(String contentId,
               String title,
               String genre,
               int releaseYear,
               double rating,
               String userId,
               String subscription,
               String viewingHistory) {

      this.contentId = contentId;
      this.title = title;
      this.genre = genre;
      this.releaseYear = releaseYear;
      this.rating = rating;
      this.userId = userId;
      this.subscription = subscription;
      this.viewingHistory = viewingHistory;
  }

  public String toString() {

      return "\nContent ID      : " + contentId +
             "\nTitle           : " + title +
             "\nGenre           : " + genre +
             "\nRelease Year    : " + releaseYear +
             "\nRating          : " + rating +
             "\nUser ID         : " + userId +
             "\nSubscription    : " + subscription +
             "\nViewing History : " + viewingHistory;
  }
}

//================== BST NODE ==================

class Node {

  MediaContent data;
  Node left;
  Node right;

  Node(MediaContent data) {

      this.data = data;
      left = null;
      right = null;
  }
}

//================== BST ==================

class BST {

  Node root;

  Node insert(Node root, MediaContent data) {

      if (root == null)
          return new Node(data);

      if (data.contentId.compareTo(root.data.contentId) < 0)
          root.left = insert(root.left, data);
      else
          root.right = insert(root.right, data);

      return root;
  }

  void inorder(Node root) {

      if (root != null) {

          inorder(root.left);
          System.out.println(root.data);
          inorder(root.right);
      }
  }
}
//================== RECOMMENDATION GRAPH ==================

class RecommendationGraph {

  HashMap<String, ArrayList<String>> graph =
          new HashMap<>();

  void addEdge(String source, String destination) {

      graph.putIfAbsent(source,
              new ArrayList<>());

      graph.get(source).add(destination);
  }

  void BFS(String start) {

      Queue<String> queue =
              new LinkedList<>();

      HashSet<String> visited =
              new HashSet<>();

      queue.add(start);
      visited.add(start);

      System.out.println("\nRecommended Content:");

      while (!queue.isEmpty()) {

          String current = queue.poll();

          System.out.println(current);

          for (String next :
                  graph.getOrDefault(current,
                          new ArrayList<>())) {

              if (!visited.contains(next)) {

                  visited.add(next);
                  queue.add(next);
              }
          }
      }
  }
}

//================== MERGE SORT ==================

class MergeSort {

  static void sort(MediaContent arr[],
                   int left,
                   int right) {

      if (left < right) {

          int mid = (left + right) / 2;

          sort(arr, left, mid);
          sort(arr, mid + 1, right);

          merge(arr, left, mid, right);
      }
  }

  static void merge(MediaContent arr[],
                    int left,
                    int mid,
                    int right) {

      int n1 = mid - left + 1;
      int n2 = right - mid;

      MediaContent L[] =
              new MediaContent[n1];

      MediaContent R[] =
              new MediaContent[n2];

      for (int i = 0; i < n1; i++)
          L[i] = arr[left + i];

      for (int j = 0; j < n2; j++)
          R[j] = arr[mid + 1 + j];

      int i = 0;
      int j = 0;
      int k = left;

      while (i < n1 && j < n2) {

          if (L[i].rating >= R[j].rating)
              arr[k++] = L[i++];
          else
              arr[k++] = R[j++];
      }

      while (i < n1)
          arr[k++] = L[i++];

      while (j < n2)
          arr[k++] = R[j++];
  }
}

//================== 0/1 KNAPSACK ==================

class Knapsack {

  static int solve(int capacity,
                   int weight[],
                   int value[],
                   int n) {

      int dp[][] =
              new int[n + 1][capacity + 1];

      for (int i = 0; i <= n; i++) {

          for (int w = 0; w <= capacity; w++) {

              if (i == 0 || w == 0)
                  dp[i][w] = 0;

              else if (weight[i - 1] <= w)

                  dp[i][w] = Math.max(
                          value[i - 1]
                                  + dp[i - 1][w - weight[i - 1]],
                          dp[i - 1][w]);

              else
                  dp[i][w] = dp[i - 1][w];
          }
      }

      return dp[n][capacity];
  }
}
//================== MAIN CLASS ==================

public class MediaVault1 {

  public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      BST bst = new BST();

      System.out.print("Enter Number of Media Contents: ");
      int n = sc.nextInt();
      sc.nextLine();

      MediaContent media[] = new MediaContent[n];

      for (int i = 0; i < n; i++) {

          System.out.println("\n------ Media " + (i + 1) + " ------");

          System.out.print("Content ID: ");
          String contentId = sc.nextLine();

          System.out.print("Movie/TV Show Title: ");
          String title = sc.nextLine();

          System.out.print("Genre: ");
          String genre = sc.nextLine();

          System.out.print("Release Year: ");
          int year = sc.nextInt();

          System.out.print("Rating: ");
          double rating = sc.nextDouble();
          sc.nextLine();

          System.out.print("User ID: ");
          String userId = sc.nextLine();

          System.out.print("Subscription Details: ");
          String subscription = sc.nextLine();

          System.out.print("Viewing History: ");
          String history = sc.nextLine();

          media[i] = new MediaContent(
                  contentId,
                  title,
                  genre,
                  year,
                  rating,
                  userId,
                  subscription,
                  history);

          bst.root = bst.insert(bst.root, media[i]);
      }

      // BST OUTPUT

      System.out.println("\n==================================");
      System.out.println("MEDIA CATALOG (BST)");
      System.out.println("==================================");

      bst.inorder(bst.root);

      // MERGE SORT OUTPUT

      MergeSort.sort(media, 0, media.length - 1);

      System.out.println("\n==================================");
      System.out.println("TOP RATED CONTENT");
      System.out.println("==================================");

      for (MediaContent m : media) {

          System.out.println(
                  m.contentId + " | " +
                  m.title + " | Rating : " +
                  m.rating);
      }

      // GRAPH RECOMMENDATION

      RecommendationGraph graph = new RecommendationGraph();

      graph.addEdge("Inception", "Interstellar");
      graph.addEdge("Inception", "Tenet");
      graph.addEdge("Interstellar", "Gravity");
      graph.addEdge("Tenet", "Memento");

      System.out.println("\n==================================");
      System.out.println("CONTENT RECOMMENDATIONS");
      System.out.println("==================================");

      graph.BFS("Inception");

      // KNAPSACK

      int bandwidth = 50;

      int size[] = {10, 20, 30};
      int value[] = {60, 100, 120};

      int optimalCacheValue = Knapsack.solve(
              bandwidth,
              size,
              value,
              size.length);

      System.out.println("\n==================================");
      System.out.println("CACHE OPTIMIZATION");
      System.out.println("==================================");
      System.out.println("Available Bandwidth : " + bandwidth);
      System.out.println("Optimal Cache Value : " + optimalCacheValue);

      sc.close();
  }
}