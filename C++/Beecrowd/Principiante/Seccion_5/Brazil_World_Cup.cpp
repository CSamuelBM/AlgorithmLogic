#include <iostream>

using namespace std;

void mundial(int n) {
    if (n == 0)
        cout << "vai ter copa!" << endl;
    else
        cout << "vai ter duas!" << endl;
}

int main() {
    int data;

    while (cin >> data)
        mundial(data);

    return 0;
}