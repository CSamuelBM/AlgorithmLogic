#include <iostream>

using namespace std;

void cal(int n) {
    int c = 0, r1, r2;
    while (c < n) {
        cin >> r1 >> r2;
        cout << r1 + r2 << endl;
        c++;
    }
}

int main() {
    int n;
    cin >> n;
    cal(n);
    return 0;
}