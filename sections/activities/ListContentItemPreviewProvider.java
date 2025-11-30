package com.moneyfarm.sections.activities;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: ActivitiesActivity.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/ListContentItemPreviewProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/sections/activities/ListContentItemPreviewConfig;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ListContentItemPreviewProvider implements PreviewParameterProvider<ListContentItemPreviewConfig> {
    public static final int $stable = 8;
    private final Sequence<ListContentItemPreviewConfig> values = SequencesKt.sequenceOf((Object[]) new ListContentItemPreviewConfig[]{new ListContentItemPreviewConfig(true, false, true, true, "CheckBox Selected - Top"), new ListContentItemPreviewConfig(false, false, true, true, "CheckBox Selected - Middle"), new ListContentItemPreviewConfig(false, true, true, true, "CheckBox Selected - Bottom"), new ListContentItemPreviewConfig(true, false, true, false, "CheckBox Unselected - Top"), new ListContentItemPreviewConfig(false, false, true, false, "CheckBox Unselected - Middle"), new ListContentItemPreviewConfig(false, true, true, false, "CheckBox Unselected - Bottom"), new ListContentItemPreviewConfig(true, false, false, true, "Radio Selected - Top"), new ListContentItemPreviewConfig(false, false, false, true, "Radio Selected - Middle"), new ListContentItemPreviewConfig(false, true, false, true, "Radio Selected - Bottom"), new ListContentItemPreviewConfig(true, false, false, false, "Radio Unselected - Top"), new ListContentItemPreviewConfig(false, false, false, false, "Radio Unselected - Middle"), new ListContentItemPreviewConfig(false, true, false, false, "Radio Unselected - Bottom")});

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<ListContentItemPreviewConfig> getValues() {
        return this.values;
    }
}
