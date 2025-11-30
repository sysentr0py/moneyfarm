package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: StickyButton.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bR4\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ds/composables/StickyButtonPreviewProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lkotlin/Triple;", "", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "Lcom/moneyfarm/ds/composables/StickyButtonOrientation;", "", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StickyButtonPreviewProvider implements PreviewParameterProvider<Triple<? extends ButtonSimpleModel[], ? extends StickyButtonOrientation, ? extends String>> {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<Triple<? extends ButtonSimpleModel[], ? extends StickyButtonOrientation, ? extends String>> getValues() {
        return SequencesKt.sequenceOf((Object[]) new Triple[]{new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Vertical, null), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Vertical, "Optional body to reinforce the action"), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Secondary", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null), new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Vertical, null), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Secondary", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null), new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Vertical, "Optional body to reinforce the action"), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Primary", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null)}, StickyButtonOrientation.Vertical, null), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Primary", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null)}, StickyButtonOrientation.Vertical, "Optional body to reinforce the action"), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Secondary", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null), new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Horizontal, null), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Secondary", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null), new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Horizontal, "Optional body to reinforce the action"), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Horizontal with long text label on button", false, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 30, null), new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 62, null)}, StickyButtonOrientation.Horizontal, "Optional body to reinforce the action"), new Triple(new ButtonSimpleModel[]{new ButtonSimpleModel("Horizontal with long text label on button", false, true, null, null, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 26, null), new ButtonSimpleModel("Primary", false, false, null, null, null, new Function0() { // from class: com.moneyfarm.ds.composables.StickyButtonPreviewProvider$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 58, null)}, StickyButtonOrientation.Horizontal, "Optional body to reinforce the action")});
    }
}
