#include <stdio.h>
#include <stdlib.h>
#include <string.h>

char* convert(char* s, int numRows) {
    // If numRows is 1, no zigzag conversion is needed, return the original string
    if (numRows == 1) return s;

    int len = strlen(s);
    // Create an array of strings for each row
    char **rows = (char **)malloc(numRows * sizeof(char *));
    for (int i = 0; i < numRows; i++) {
        rows[i] = (char *)malloc((len + 1) * sizeof(char));  // Maximum size for each row
        rows[i][0] = '\0';  // Initialize with empty string
    }

    int currentRow = 0;
    int goingDown = 0;  // Flag to track direction: down or up

    // Traverse the input string and assign characters to respective rows
    for (int i = 0; i < len; i++) {
        // Add character to the current row
        int rowLength = strlen(rows[currentRow]);
        rows[currentRow][rowLength] = s[i];
        rows[currentRow][rowLength + 1] = '\0';

        // If we are at the top or bottom row, change direction
        if (currentRow == 0 || currentRow == numRows - 1) {
            goingDown = !goingDown;
        }

        // Move to the next row based on the direction
        currentRow += goingDown ? 1 : -1;
    }

    // Allocate memory for the result string
    char* result = (char*)malloc((len + 1) * sizeof(char));
    result[0] = '\0';  // Initialize the result string

    // Concatenate all the rows into the result
    for (int i = 0; i < numRows; i++) {
        strcat(result, rows[i]);
        free(rows[i]);  // Free each row after use
    }

    free(rows);  // Free the rows array
    return result;
}
