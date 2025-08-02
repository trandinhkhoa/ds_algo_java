package com.mycompany.app.OOP;

import java.util.HashMap;
import java.util.Map;

public class Tries {
    class Trie {

        Map<Character, Map> innerTrie = new HashMap<>();

        public Trie() {

        }

        public void insert(String word) {
            Map<Character, Map> trieNode = this.innerTrie;
            for (char c : word.toCharArray()) {
                if (trieNode.containsKey(c)) {
                    trieNode = trieNode.get(c);
                } else {
                    // if the current dict does not have the character , insert it and move down
                    trieNode.put(c, new HashMap<Character, Map>());
                    trieNode = trieNode.get(c);
                }
            }
            // mark the end of a word
            trieNode.put('*', null);
        }

        public boolean search(String word) {
            Map<Character, Map> trieNode = this.innerTrie;
            // move down the trie
            for (char c : word.toCharArray()) {
                if (trieNode.containsKey(c)) {
                    trieNode = trieNode.get(c);
                } else {
                    // return as soon as a char in the searchword is not found
                    return false;
                }
            }
            // check if the searchword really exist as its own word instead of just a prefix
            return trieNode.containsKey('*');
        }

        public boolean startsWith(String prefix) {
            Map<Character, Map> trieNode = this.innerTrie;
            // move down the trie
            for (char c : prefix.toCharArray()) {
                if (trieNode.containsKey(c)) {
                    trieNode = trieNode.get(c);
                } else {
                    // return as soon as a char in the searchword is not found
                    return false;
                }
            }
            return true;
        }
    }

    class WordDictionary {

        Map<Character, Map> innerTrie = new HashMap<>();

        public WordDictionary() {

        }

        public void addWord(String word) {
            Map<Character, Map> trieNode = this.innerTrie;
            for (char c : word.toCharArray()) {
                if (trieNode.containsKey(c)) {
                    trieNode = trieNode.get(c);
                } else {
                    trieNode.put(c, new HashMap<Character, Map>());
                    trieNode = trieNode.get(c);
                }
            }
            trieNode.put('*', null);
        }

        public boolean searchHelper(String searchWord, Map<Character, Map> trieNode) {
            for (int index = 0; index < searchWord.length(); index++) {
                char c = searchWord.charAt(index);
                if (c == '.') {
                    // . can be any candidate in the current trie node
                    for (Map.Entry<Character, Map> candidatesNode : trieNode.entrySet()) {
                        // move c to the next and mvoe trieNode to candidatesNode.childs()
                        // repeat the same logic
                        // dont go down if the current candidate is a termination. this guarantee trieNode will never be null
                        if (candidatesNode.getKey() != '*'
                                && searchHelper(searchWord.substring(index + 1), candidatesNode.getValue())) {
                            return true;
                        }
                    }
                    // return false if none of the current candidates match
                    return false;
                } else {
                    if (trieNode.containsKey(c)) {
                        trieNode = trieNode.get(c);
                    } else {
                        return false;
                    }
                }
            }

            return trieNode.containsKey('*');
        }

        public boolean search(String word) {
            Map<Character, Map> trieNode = this.innerTrie;
            return searchHelper(word, trieNode);
        }
    }
}
