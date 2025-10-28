import java.util.*;

public class WordCountTest {
    public static void main(String[] args) {
        String article = "The Java programming language is a high-level, class-based, " +
                "object-oriented programming language. Java is designed to have as few " +
                "implementation dependencies as possible. The Java language derives much " +
                "of its syntax from C and C++, but has fewer low-level facilities than either. " +
                "The Java runtime provides dynamic capabilities, such as reflection and runtime " +
                "code modification, that are typically not available in traditional compiled languages.";

        article = article.replaceAll("[^a-zA-Z\\s]", "");
        article = article.toLowerCase();

        String[] words = article.split("\\s+");

        Map<String, Integer> wordCountMap = new HashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
            }
        }

        List<Map.Entry<String, Integer>> wordList = new ArrayList<>(wordCountMap.entrySet());

        wordList.sort((e1, e2) -> {
            int countCompare = e2.getValue().compareTo(e1.getValue());
            if (countCompare != 0) {
                return countCompare;
            }
            return e1.getKey().compareTo(e2.getKey());
        });

        System.out.println("英文文章单词统计结果（按出现次数降序，次数相同按字典序排列）:");
        System.out.println("=======================================================");
        for (Map.Entry<String, Integer> entry : wordList) {
            System.out.printf("%-20s : %d%n", entry.getKey(), entry.getValue());
        }
        System.out.println("=======================================================");
        System.out.println("总单词数: " + words.length);
        System.out.println("不同单词数: " + wordCountMap.size());
    }
}
