/*
Question 1: Global Autocomplete System (Trie)

Build a Trie-based system that stores up to 1 million strings.
Implement a function that returns the top 5 most frequent suggestions
for a given prefix.

Complexity Requirement:
Prefix search must be O(L), where L is the length of the prefix.
*/

import java.util.*;

class AutocompleteSystem {

    class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        List<String> topFiveWords = new ArrayList<>();  
        boolean isEnd = false;
    }

    private TrieNode rootNode = new TrieNode();
    private Map<String, Integer> wordFrequency = new HashMap<>();

    public void insertWord(String word) {
        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);

        TrieNode current = rootNode;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }
        current.isEnd = true;

        updateAllPrefixes(rootNode, "", word);
    }

    private void updateAllPrefixes(TrieNode node, String prefixSoFar, String insertedWord) {
        List<String> allCompletions = new ArrayList<>();
        collectWords(node, prefixSoFar, allCompletions);

        allCompletions.sort((a, b) -> {
            int fdiff = wordFrequency.get(b) - wordFrequency.get(a);
            return fdiff != 0 ? fdiff : a.compareTo(b);
        });

        node.topFiveWords = allCompletions.size() > 5 
            ? allCompletions.subList(0, 5) : allCompletions;

        for (char ch : node.children.keySet()) {
            updateAllPrefixes(node.children.get(ch), prefixSoFar + ch, insertedWord);
        }
    }

    private void collectWords(TrieNode node, String prefix, List<String> words) {
        if (node.isEnd) {
            words.add(prefix);
        }
        for (char ch : node.children.keySet()) {
            collectWords(node.children.get(ch), prefix + ch, words);
        }
    }

    public List<String> searchPrefix(String prefix) {
        TrieNode currentNode = rootNode;
        for (char ch : prefix.toCharArray()) {
            if (!currentNode.children.containsKey(ch)) return new ArrayList<>();
            currentNode = currentNode.children.get(ch);
        }
        return new ArrayList<>(currentNode.topFiveWords);  
    }
}
