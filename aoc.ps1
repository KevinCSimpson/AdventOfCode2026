param(
  [Parameter(Mandatory=$true)][int]$Day,
  [Parameter(Mandatory=$true)][int]$Puzzle
)

sbt "run $Day $Puzzle"
