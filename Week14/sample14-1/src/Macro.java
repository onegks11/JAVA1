public class Macro {
    enum Student{
        id, name
    }
    enum Subject{
        Kor("국어"), Eng("영어"), Math("수학");
        private String name;

        Subject(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    enum Item{
        Sum, ClassRank, GradeRank
    }
}
