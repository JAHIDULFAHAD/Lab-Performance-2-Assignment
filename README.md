# OAuth2 Authorization Server Verification

## Services
- Authorization Server: http://localhost:9000
- HR Resource Server: http://localhost:8081
- Finance Resource Server: http://localhost:8083

## Verification
1. JWT token is generated using OAuth2 Authorization Code flow.
2. HR API (/hr/info) is accessible with HR token → 200 OK.
3. Finance API (/finance/info) is accessible with Finance token → 200 OK.
4. Cross access (HR token on Finance API) returns → 403 Forbidden.

## Optional Manual Test (If Required)
Access token can be obtained from:
POST http://localhost:9000/oauth2/token  
Using Authorization Code flow parameters (grant_type, code, redirect_uri).

This confirms scope-based authorization is correctly implemented.
