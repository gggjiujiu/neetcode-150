import java.util.*;

public class TopFrequentElements {
  // Time complexity: O(n log n)
  // Space complexity: O(n)
  public int[] topKFrequentSorting(int[] nums, int k) {
    Map<Integer, Integer> frequencyByNum = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      frequencyByNum.put(nums[i], frequencyByNum.getOrDefault(nums[i], 0) + 1);
    }

    List<int[]> frequencyAndNumPairs = new ArrayList<>();
    for (Map.Entry<Integer, Integer> entry : frequencyByNum.entrySet()) {
      frequencyAndNumPairs.add(new int[]{entry.getValue(), entry.getKey()});
    }

    // frequencyAndNumPairs.sort(new Comparator<int[]>(){
    //     @Override
    //     public int compare(int[] a, int[] b) {
    //         return b[0] - a[0];
    //     }
    // })
    frequencyAndNumPairs.sort((a, b) -> b[0] - a[0]);

    int[] topKFrequentNums = new int[k];
    for (int i = 0; i < k; i++) {
      topKFrequentNums[i] = frequencyAndNumPairs.get(i)[1];
    }

    return topKFrequentNums;
  }

  // Time complexity: O(n)
  // Space complexity: O(n)
  // Sorting distinct frequencies takes O(f log f), where f = O(sqrt(n)).
  public int[] topKFrequentGroupingAndSorting(int[] nums, int k) {
    Map<Integer, Integer> frequencyByNum = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      frequencyByNum.put(nums[i], frequencyByNum.getOrDefault(nums[i], 0) + 1);
    }

    Map<Integer, List<Integer>> numsByFrequency = new HashMap<>();
    for (Integer num : frequencyByNum.keySet()) {
      Integer frequency = frequencyByNum.get(num);
      if (numsByFrequency.containsKey(frequency)) {
        numsByFrequency.get(frequency).add(num);
      } else {
        List<Integer> numsWithSameFrequency = new ArrayList<>();
        numsWithSameFrequency.add(num);
        numsByFrequency.put(frequency, numsWithSameFrequency);
      }
    }

    Integer[] sortedFrequencies = numsByFrequency.keySet().toArray(new Integer[0]);
    Arrays.sort(sortedFrequencies);

    List<Integer> topKFrequentNums = new ArrayList<>();
    for (int i = 0; i < sortedFrequencies.length && topKFrequentNums.size() < k; i++) {
      int idx = sortedFrequencies.length - i - 1;
      List<Integer> numsWithSameFrequency = numsByFrequency.get(sortedFrequencies[idx]);
      for (Integer num : numsWithSameFrequency) {
        if (topKFrequentNums.size() < k) {
          topKFrequentNums.add(num);
        } else {
          break;
        }
      }
    }

    int[] result = new int[topKFrequentNums.size()];
    for (int i = 0; i < topKFrequentNums.size(); i++) {
      result[i] = topKFrequentNums.get(i);
    }
    return result;
  }

  // Time complexity: O(n)
  // Space complexity: O(n)
  public int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> frequencyByNum = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      frequencyByNum.put(nums[i], frequencyByNum.getOrDefault(nums[i], 0) + 1);
    }

    List<Integer>[] freqGroups = new List[nums.length + 1];

    for(int i = 0; i < nums.length + 1; i++) {
      freqGroups[i] = new ArrayList<Integer>();
    }

    for(Map.Entry<Integer, Integer> numAndFreqPair : frequencyByNum.entrySet()) {
      freqGroups[numAndFreqPair.getValue()].add(numAndFreqPair.getKey());
    }

    int[] topKFreqNums = new int[k];
    int idx = 0;
    for(int i = freqGroups.length - 1; i >= 1 && idx < k; i--) {
      for(int num : freqGroups[i]) {
        topKFreqNums[idx] = num;
        if(idx == (k - 1)) {
          return topKFreqNums;
        }
        idx++;
      }
    }

    return topKFreqNums;
  }

  public static void main(String[] args) {
    TopFrequentElements tfe = new TopFrequentElements();
    int[] nums = new int[]{1, 2, 2, 3, 3, 4, 4};
    int k = 3;
    System.out.println(Arrays.toString(tfe.topKFrequent(nums, k)));
  }
}
