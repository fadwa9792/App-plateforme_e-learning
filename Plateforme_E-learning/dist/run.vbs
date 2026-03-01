Set WshShell = CreateObject("WScript.Shell")
WshShell.Run "javaw -cp ""lib/*;Plateforme_E-learning.jar"" ui.Auth", 0
Set WshShell = Nothing