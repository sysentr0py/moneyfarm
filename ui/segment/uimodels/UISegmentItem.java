package com.moneyfarm.ui.segment.uimodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UISegmentItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/segment/uimodels/UISegmentItem;", "", "title", "", "subtitle", "position", "", "titleMaxLines", "subtitleMaxLines", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;III)V", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getPosition", "()I", "getTitleMaxLines", "getSubtitleMaxLines", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class UISegmentItem {
    public static final int $stable = 8;
    private final int position;
    private final CharSequence subtitle;
    private final int subtitleMaxLines;
    private final CharSequence title;
    private final int titleMaxLines;

    public static /* synthetic */ UISegmentItem copy$default(UISegmentItem uISegmentItem, CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            charSequence = uISegmentItem.title;
        }
        if ((i4 & 2) != 0) {
            charSequence2 = uISegmentItem.subtitle;
        }
        if ((i4 & 4) != 0) {
            i = uISegmentItem.position;
        }
        if ((i4 & 8) != 0) {
            i2 = uISegmentItem.titleMaxLines;
        }
        if ((i4 & 16) != 0) {
            i3 = uISegmentItem.subtitleMaxLines;
        }
        int i5 = i3;
        int i6 = i;
        return uISegmentItem.copy(charSequence, charSequence2, i6, i2, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSubtitleMaxLines() {
        return this.subtitleMaxLines;
    }

    public final UISegmentItem copy(CharSequence title, CharSequence subtitle, int position, int titleMaxLines, int subtitleMaxLines) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new UISegmentItem(title, subtitle, position, titleMaxLines, subtitleMaxLines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISegmentItem)) {
            return false;
        }
        UISegmentItem uISegmentItem = (UISegmentItem) other;
        return Intrinsics.areEqual(this.title, uISegmentItem.title) && Intrinsics.areEqual(this.subtitle, uISegmentItem.subtitle) && this.position == uISegmentItem.position && this.titleMaxLines == uISegmentItem.titleMaxLines && this.subtitleMaxLines == uISegmentItem.subtitleMaxLines;
    }

    public int hashCode() {
        int hashCode = this.title.hashCode() * 31;
        CharSequence charSequence = this.subtitle;
        return ((((((hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.position)) * 31) + Integer.hashCode(this.titleMaxLines)) * 31) + Integer.hashCode(this.subtitleMaxLines);
    }

    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.subtitle;
        return "UISegmentItem(title=" + ((Object) charSequence) + ", subtitle=" + ((Object) charSequence2) + ", position=" + this.position + ", titleMaxLines=" + this.titleMaxLines + ", subtitleMaxLines=" + this.subtitleMaxLines + ")";
    }

    public UISegmentItem(CharSequence title, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.subtitle = charSequence;
        this.position = i;
        this.titleMaxLines = i2;
        this.subtitleMaxLines = i3;
    }

    public /* synthetic */ UISegmentItem(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, i, (i4 & 8) != 0 ? 1 : i2, (i4 & 16) != 0 ? 1 : i3);
    }

    public final int getPosition() {
        return this.position;
    }

    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    public final int getSubtitleMaxLines() {
        return this.subtitleMaxLines;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }
}
