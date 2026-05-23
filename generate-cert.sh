#!/usr/bin/env bash

set -e

CERT_DIR="./certs"
DAYS=10000
CN="raspberry.local"

echo "Creating certificate directory: $CERT_DIR"
mkdir -p "$CERT_DIR"

echo "Generating self-signed certificate (valid $DAYS days)..."
openssl req -x509 -nodes \
  -days "$DAYS" \
  -newkey rsa:2048 \
  -keyout "$CERT_DIR/key.pem" \
  -out "$CERT_DIR/cert.pem" \
  -subj "/CN=$CN"

echo ""
echo "Done. Files created:"
echo "  $CERT_DIR/cert.pem  (certificate)"
echo "  $CERT_DIR/key.pem   (private key)"
echo ""
echo "Restart the stack with: docker compose up --build -d"