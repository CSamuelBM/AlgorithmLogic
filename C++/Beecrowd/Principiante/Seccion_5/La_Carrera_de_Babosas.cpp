#include <iostream>

using namespace std;

void clasif(int n, int arr[]) {
    int  m = arr[0];
    for (int i = 0; i < n; i++) {
        if (arr[i] > m)
            m = arr[i];
    }
    if (m < 10)
        cout << 1;
    else if (m >= 10 && m < 20)
        cout << 2;
    else if (m >= 20)
        cout << 3;
}

int main() {
    int n, c = 0;
    while (cin >> n) {
        int arr[n];
        while (c < n) {
            cin >> arr[c];
            c++;
        }
        clasif(n, arr);
    }
    return 0;
}