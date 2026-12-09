#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
git clone https://github.com/riyadmondol2006/WakeNudge.git upstream
git -C upstream rev-parse HEAD
