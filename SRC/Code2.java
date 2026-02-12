//Opgave 2 Grade calculator:

int assignmentPoints = 0;
int examPoints= 0;
int projectPoints = 0;

void addAssignmentPoints(int points){
assignmentPoints+= points;

}

void addExamPoints (int points) {
examPoints+= points;
}

void addProjectPoints (int points) {
projectPoints += points;

}
void printTotal(){
    int total = assignmentPoints+ examPoints + projectPoints;
    System.out.println("Total score:" + total);
}

void main (){
addAssignmentPoints(25);
addExamPoints(40);
addProjectPoints(30);

printTotal();

}