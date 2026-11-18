package datastructure;

import model.HasilEvaluasiMK;

public class HasilEvaluasiNode {
    public HasilEvaluasiMK data;
    public HasilEvaluasiNode next;

    public HasilEvaluasiNode(HasilEvaluasiMK data) {
        this.data = data;
        this.next = null;
    }
}

