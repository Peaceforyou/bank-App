#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    
    int N, Q;
    cin >> N >> Q;
    vector<vector<int>> g(N + 1);
    
    for (int i = 0; i < Q; i++) {
        int l, r;
        cin >> l >> r;
        --l;
        g[l].push_back(r);
        g[r].push_back(l);
    }
    vector<int> dist(N + 1, -1);
    queue<int> q;
    dist[0] = 0;
    q.push(0);
    
    while (!q.empty()) {
        int v = q.front();
        q.pop();
        for (int to : g[v]) {
            if (dist[to] == -1) {
                dist[to] = dist[v] + 1;
                q.push(to);
            }
        }
    }
    if (dist[N] == -1) {
        cout << "No\n";
    } else {
        cout << "Yes\n" << dist[N] << "\n";
    }
    return 0;
}