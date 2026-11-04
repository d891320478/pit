#include<cstdio>
#include<cstdlib>
#include<cstring>
#include<cmath>
#include<iostream>
#include<algorithm>
#include<string>
#include<map>
#include<set>
#include<queue>
#include<stack>
#include<ctime>
#include<vector>
#include<utility>
using namespace std;

#define INF (1<<30)
#define EPS 1e-6
#define PI acos(-1)
#define lowbit(x) ((x) & (-(x)))
#define IDX(l,r) ((l)+(r) | (l)!=(r))
#define ABS(x) ((x)>0?(x):-(x))
#define SET(a,b) memset(a,b,sizeof(a))
#define N 500
struct point { double x, y; }p[N];
double dist[N][N];
struct lis { double a;	bool flag;	int id; }lit[10 * N];
double dis(point a, point b) { return sqrt(pow(a.x - b.x, 2.0) + pow(a.y - b.y, 2.0)); }
int cmp(const lis& a, const lis& b) { if (a.a < b.a)return 1; if (a.a == b.a)return a.id > b.id; return 0; }

class Solution {
public:
    int* init(int n) {
        int a[100001] = {0};
        int b[500];
        b[0] = 0;
        int x = 0;
        for (int i = 1; x + i <= n; ++i) {
            x += i;
            a[x] = i;
            b[++b[0]] = x;
        }
        for (int i = 0; i <= n; ++i) {
            if (a[i] == 0) {
                for (int j = b[0]; j > 0; --j) {
                    if (i < b[j]) {
                        continue;
                    }
                    if (a[i] == 0 || a[i] > a[b[j]] + 1 + a[i - b[j]]) {
                        a[i] = a[b[j]] + 1 + a[i - b[j]];
                    }
                }
            }
        }
        return a;
    }
    int minDays(int n) {
        int *a = init(n);
        return a[n];
    }
};
int main() {

    return 0;
}