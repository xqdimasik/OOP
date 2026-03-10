import org.example.model.Tweet;
import org.example.util.TweetLoader;
import java.util.List;


void main() {

    List<Tweet>tweets = TweetLoader.loaderTweets("C:/Users/user/IdeaProjects/Lab1_OOP/data/cali_tweets2014.txt");
    System.out.println(tweets.size());
    for(Tweet tweet : tweets){
        System.out.println(tweet);
    }
}

