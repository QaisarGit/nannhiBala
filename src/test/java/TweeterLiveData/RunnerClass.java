package TweeterLiveData;

public class RunnerClass extends heBaseClass {
	
	public static void main(String[] args) {
        RunnerClass runner = new RunnerClass();
        runner.initializeDriver();

        TheExtractionLogic extractor = new TheExtractionLogic(runner.driver);

        // Indian Perspective: Keywords for major parties/topics
        String[] electionKeywords = {"#IndianElections", "#Modi", "#RahulGandhi", "#HinglishPolitics"};

        try {                 	
            for (String keyword : electionKeywords) {
                System.out.println("\nSearching for: " + keyword);
                extractor.searchHashtag(keyword);
                Thread.sleep(5000); // Wait for results to load
                extractor.collectLiveTweets(5); // Collect top 5 live tweets per keyword
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            runner.tearDown();
        }
    }

}
