@echo off
REM Double-click to start Dummy Desk. The first time, it installs its small add-ons (requirements.txt).
cd /d "%~dp0"
set PY=py
where py >nul 2>nul || set PY=python
%PY% -m pip install --quiet --user -r requirements.txt
%PY% dummy_desk.py %*
pause
