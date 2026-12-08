import http from 'k6/http';
import { check, sleep } from 'k6';

const base = __ENV.BASE_URL || 'http://localhost:8080';
export const options = {
  stages: [
    { duration: '30s', target: 5 },
    { duration: '2m', target: 10 },
    { duration: '30s', target: 0 },
  ],
  thresholds: {
    http_req_failed: ['rate<0.01'],
    http_req_duration: ['p(95)<1000'],
  },
};
export default function () {
  const list = http.get(`${base}/api/assets`);
  check(list, { 'asset list returns 200': r => r.status === 200 });
  const analytics = http.get(`${base}/api/analytics/summary`);
  check(analytics, { 'analytics returns 200': r => r.status === 200 });
  sleep(1);
}
