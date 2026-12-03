import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {
  public boolean isValidSudoku(char[][] board) {
    // Check each row and column
    for (int i = 0; i < 9; i++) {
      Set<Character> rowHashSet = new HashSet<>();
      Set<Character> colHashSet = new HashSet<>();
      for (int j = 0; j < 9; j++) {
        char rowNum = board[i][j];
        char colNum = board[j][i];
        if (rowNum != '.' && rowHashSet.contains(rowNum))
          return false;
        else
          rowHashSet.add(rowNum);
        if (colNum != '.' && colHashSet.contains(colNum))
          return false;
        else
          colHashSet.add(colNum);
      }

      // Check each sub-box
      Set<Character> subBoxHashSet = new HashSet<>();
      int subBoxRow = i / 3; // 1/3 = 0
      int subBoxCol = i % 3; // 1%3 = 1
      for (int row = subBoxRow * 3; row < (subBoxRow * 3 + 3); row++) {
        for (int col = subBoxCol * 3; col < (subBoxCol * 3 + 3); col++) {
          char subBoxNum = board[row][col];
          if (subBoxNum != '.' && subBoxHashSet.contains(subBoxNum))
            return false;
          else
            subBoxHashSet.add(subBoxNum);
        }
      }
    }

    return true;
  }
}
