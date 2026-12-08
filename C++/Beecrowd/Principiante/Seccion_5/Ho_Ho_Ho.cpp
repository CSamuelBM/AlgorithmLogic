#include <iostream>

using namespace std;

void greeting(int n) {
    for (int i = 0; i < n; i++) {
        if (i != n-1)
            cout << "Ho ";
        else
            cout << "Ho!" << endl;
    }
}

int main () {
    int n;
    cin >> n;
    greeting(n);
    return 0;
}
