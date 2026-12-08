#include <cstdio>
#include <iomanip>

int minimo(int n, int i, int j) {
    int izq = n - i - 1;
    int der = n - j - 1;
    int min = i;

    if (j < min && j < izq && j < der)
        min = j;
    else if (izq < min && izq < der)
        min = izq;
    else if (der < min)
        min = der;

    return min + 1;
}

void matriz(int n) {
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            if (j == 0)
                printf("%3d", minimo(n, i, j));
            else
                printf("%4d", minimo(n, i, j));
        }
        printf("\n");
    }
    printf("\n");
}

int main() {

    int opc;

    while (true) {
        scanf("%d", &opc);

        if (opc == 0)
            return 0;

        matriz(opc);
    }

}