package com.moneyfarm.ui.tab;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TabViewStyle.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/tab/TabViewStyle;", "", "selectedCardBackgroundColorRes", "", "selectedTitleColorRes", "defaultTitleColorRes", "segmentBackgroundColorRes", "segmentStrokeColorRes", "<init>", "(Ljava/lang/String;IIIIII)V", "getSelectedCardBackgroundColorRes", "()I", "getSelectedTitleColorRes", "getDefaultTitleColorRes", "getSegmentBackgroundColorRes", "getSegmentStrokeColorRes", "Chart", "SecondarySegment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TabViewStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabViewStyle[] $VALUES;
    public static final TabViewStyle Chart = new TabViewStyle("Chart", 0, R.color.SpaceSurfaceRegular, R.color.TextLabelLight, R.color.TextLabelLight, R.color.InterfaceNeutralLightest, R.color.InterfaceNeutralLight);
    public static final TabViewStyle SecondarySegment = new TabViewStyle("SecondarySegment", 1, R.color.SpaceSurfaceRegular, R.color.TextLabelRegular, R.color.TextLabelLight, R.color.InterfaceNeutralLightest, android.R.color.transparent);
    private final int defaultTitleColorRes;
    private final int segmentBackgroundColorRes;
    private final int segmentStrokeColorRes;
    private final int selectedCardBackgroundColorRes;
    private final int selectedTitleColorRes;

    private static final /* synthetic */ TabViewStyle[] $values() {
        return new TabViewStyle[]{Chart, SecondarySegment};
    }

    public static EnumEntries<TabViewStyle> getEntries() {
        return $ENTRIES;
    }

    public static TabViewStyle valueOf(String str) {
        return (TabViewStyle) Enum.valueOf(TabViewStyle.class, str);
    }

    public static TabViewStyle[] values() {
        return (TabViewStyle[]) $VALUES.clone();
    }

    private TabViewStyle(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        this.selectedCardBackgroundColorRes = i2;
        this.selectedTitleColorRes = i3;
        this.defaultTitleColorRes = i4;
        this.segmentBackgroundColorRes = i5;
        this.segmentStrokeColorRes = i6;
    }

    public final int getSelectedCardBackgroundColorRes() {
        return this.selectedCardBackgroundColorRes;
    }

    public final int getSelectedTitleColorRes() {
        return this.selectedTitleColorRes;
    }

    public final int getDefaultTitleColorRes() {
        return this.defaultTitleColorRes;
    }

    public final int getSegmentBackgroundColorRes() {
        return this.segmentBackgroundColorRes;
    }

    public final int getSegmentStrokeColorRes() {
        return this.segmentStrokeColorRes;
    }

    static {
        TabViewStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
