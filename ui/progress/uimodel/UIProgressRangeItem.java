package com.moneyfarm.ui.progress.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UIProgressRangeItem.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J]\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\u00062\b\b\u0003\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/ui/progress/uimodel/UIProgressRangeItem;", "", "leftText", "", "rightText", "minRange", "", "maxRange", "scala", "rangeVisibility", "", "colorBgDefault", "colorProgress", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIIZII)V", "getLeftText", "()Ljava/lang/String;", "getRightText", "getMinRange", "()I", "getMaxRange", "getScala", "getRangeVisibility", "()Z", "getColorBgDefault", "getColorProgress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class UIProgressRangeItem {
    public static final int $stable = 0;
    private final int colorBgDefault;
    private final int colorProgress;
    private final String leftText;
    private final int maxRange;
    private final int minRange;
    private final boolean rangeVisibility;
    private final String rightText;
    private final int scala;

    public static /* synthetic */ UIProgressRangeItem copy$default(UIProgressRangeItem uIProgressRangeItem, String str, String str2, int i, int i2, int i3, boolean z, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = uIProgressRangeItem.leftText;
        }
        if ((i6 & 2) != 0) {
            str2 = uIProgressRangeItem.rightText;
        }
        if ((i6 & 4) != 0) {
            i = uIProgressRangeItem.minRange;
        }
        if ((i6 & 8) != 0) {
            i2 = uIProgressRangeItem.maxRange;
        }
        if ((i6 & 16) != 0) {
            i3 = uIProgressRangeItem.scala;
        }
        if ((i6 & 32) != 0) {
            z = uIProgressRangeItem.rangeVisibility;
        }
        if ((i6 & 64) != 0) {
            i4 = uIProgressRangeItem.colorBgDefault;
        }
        if ((i6 & 128) != 0) {
            i5 = uIProgressRangeItem.colorProgress;
        }
        int i7 = i4;
        int i8 = i5;
        int i9 = i3;
        boolean z2 = z;
        return uIProgressRangeItem.copy(str, str2, i, i2, i9, z2, i7, i8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLeftText() {
        return this.leftText;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRightText() {
        return this.rightText;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMinRange() {
        return this.minRange;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMaxRange() {
        return this.maxRange;
    }

    /* renamed from: component5, reason: from getter */
    public final int getScala() {
        return this.scala;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getRangeVisibility() {
        return this.rangeVisibility;
    }

    /* renamed from: component7, reason: from getter */
    public final int getColorBgDefault() {
        return this.colorBgDefault;
    }

    /* renamed from: component8, reason: from getter */
    public final int getColorProgress() {
        return this.colorProgress;
    }

    public final UIProgressRangeItem copy(String leftText, String rightText, int minRange, int maxRange, int scala, boolean rangeVisibility, int colorBgDefault, int colorProgress) {
        return new UIProgressRangeItem(leftText, rightText, minRange, maxRange, scala, rangeVisibility, colorBgDefault, colorProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIProgressRangeItem)) {
            return false;
        }
        UIProgressRangeItem uIProgressRangeItem = (UIProgressRangeItem) other;
        return Intrinsics.areEqual(this.leftText, uIProgressRangeItem.leftText) && Intrinsics.areEqual(this.rightText, uIProgressRangeItem.rightText) && this.minRange == uIProgressRangeItem.minRange && this.maxRange == uIProgressRangeItem.maxRange && this.scala == uIProgressRangeItem.scala && this.rangeVisibility == uIProgressRangeItem.rangeVisibility && this.colorBgDefault == uIProgressRangeItem.colorBgDefault && this.colorProgress == uIProgressRangeItem.colorProgress;
    }

    public int hashCode() {
        String str = this.leftText;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rightText;
        return ((((((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.minRange)) * 31) + Integer.hashCode(this.maxRange)) * 31) + Integer.hashCode(this.scala)) * 31) + Boolean.hashCode(this.rangeVisibility)) * 31) + Integer.hashCode(this.colorBgDefault)) * 31) + Integer.hashCode(this.colorProgress);
    }

    public String toString() {
        return "UIProgressRangeItem(leftText=" + this.leftText + ", rightText=" + this.rightText + ", minRange=" + this.minRange + ", maxRange=" + this.maxRange + ", scala=" + this.scala + ", rangeVisibility=" + this.rangeVisibility + ", colorBgDefault=" + this.colorBgDefault + ", colorProgress=" + this.colorProgress + ")";
    }

    public UIProgressRangeItem(String str, String str2, int i, int i2, int i3, boolean z, int i4, int i5) {
        this.leftText = str;
        this.rightText = str2;
        this.minRange = i;
        this.maxRange = i2;
        this.scala = i3;
        this.rangeVisibility = z;
        this.colorBgDefault = i4;
        this.colorProgress = i5;
    }

    public final String getLeftText() {
        return this.leftText;
    }

    public final String getRightText() {
        return this.rightText;
    }

    public final int getMinRange() {
        return this.minRange;
    }

    public final int getMaxRange() {
        return this.maxRange;
    }

    public final int getScala() {
        return this.scala;
    }

    public final boolean getRangeVisibility() {
        return this.rangeVisibility;
    }

    public final int getColorBgDefault() {
        return this.colorBgDefault;
    }

    public final int getColorProgress() {
        return this.colorProgress;
    }
}
