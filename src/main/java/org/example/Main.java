import org.example.model.GeoPoint;
import org.example.model.Tweet;
import org.example.util.StateLoader;
import org.example.util.TweetLoader;
import java.util.List;
 import java.util.Map;


void main() {

    List<Tweet>tweets = TweetLoader.loaderTweets("C:/Users/user/IdeaProjects/Lab1_OOP/data/cali_tweets2014.txt");
    System.out.println(tweets.size());
    for(Tweet tweet : tweets){
        System.out.println(tweet);
    }
    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------");

    Map<String, List<GeoPoint>>tates = StateLoader.loadStates("C:/Users/user/IdeaProjects/Lab1_OOP/data/states.json");
    System.out.println(tates.size());
}

