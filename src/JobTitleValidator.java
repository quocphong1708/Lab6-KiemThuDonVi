public class JobTitleValidator {

    public boolean isValidTitle(String title) {
        return title != null && title.length() > 0 && title.length() <= 100;
    }

    public boolean isValidDescription(String desc) {
        return desc != null && desc.length() <= 400;
    }
}
