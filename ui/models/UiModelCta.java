package com.moneyfarm.ui.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.ButtonSimple;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiModelCta.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002!\"B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/moneyfarm/ui/models/UiModelCta;", "Landroid/os/Parcelable;", "style", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "label", "", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "<init>", "(Lcom/moneyfarm/ui/ButtonSimple$Style;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta$Action;)V", "getStyle", "()Lcom/moneyfarm/ui/ButtonSimple$Style;", "getLabel", "()Ljava/lang/String;", "getAction", "()Lcom/moneyfarm/ui/models/UiModelCta$Action;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Action", "StubAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class UiModelCta implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<UiModelCta> CREATOR = new Creator();
    private final Action action;
    private final String label;
    private final ButtonSimple.Style style;

    /* compiled from: UiModelCta.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/models/UiModelCta$Action;", "Landroid/os/Parcelable;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface Action extends Parcelable {
    }

    /* compiled from: UiModelCta.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Creator implements Parcelable.Creator<UiModelCta> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UiModelCta createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UiModelCta((ButtonSimple.Style) parcel.readSerializable(), parcel.readString(), (Action) parcel.readParcelable(UiModelCta.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UiModelCta[] newArray(int i) {
            return new UiModelCta[i];
        }
    }

    public static /* synthetic */ UiModelCta copy$default(UiModelCta uiModelCta, ButtonSimple.Style style, String str, Action action, int i, Object obj) {
        if ((i & 1) != 0) {
            style = uiModelCta.style;
        }
        if ((i & 2) != 0) {
            str = uiModelCta.label;
        }
        if ((i & 4) != 0) {
            action = uiModelCta.action;
        }
        return uiModelCta.copy(style, str, action);
    }

    /* renamed from: component1, reason: from getter */
    public final ButtonSimple.Style getStyle() {
        return this.style;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    public final UiModelCta copy(ButtonSimple.Style style, String label, Action action) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        return new UiModelCta(style, label, action);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiModelCta)) {
            return false;
        }
        UiModelCta uiModelCta = (UiModelCta) other;
        return Intrinsics.areEqual(this.style, uiModelCta.style) && Intrinsics.areEqual(this.label, uiModelCta.label) && Intrinsics.areEqual(this.action, uiModelCta.action);
    }

    public int hashCode() {
        return (((this.style.hashCode() * 31) + this.label.hashCode()) * 31) + this.action.hashCode();
    }

    public String toString() {
        return "UiModelCta(style=" + this.style + ", label=" + this.label + ", action=" + this.action + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.style);
        dest.writeString(this.label);
        dest.writeParcelable(this.action, flags);
    }

    public UiModelCta(ButtonSimple.Style style, String label, Action action) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        this.style = style;
        this.label = label;
        this.action = action;
    }

    public /* synthetic */ UiModelCta(ButtonSimple.Style style, String str, StubAction stubAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(style, str, (i & 4) != 0 ? StubAction.INSTANCE : stubAction);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ButtonSimple.Style getStyle() {
        return this.style;
    }

    /* compiled from: UiModelCta.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ui/models/UiModelCta$StubAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class StubAction implements Action {
        public static final int $stable = 0;
        public static final StubAction INSTANCE = new StubAction();
        public static final Parcelable.Creator<StubAction> CREATOR = new Creator();

        /* compiled from: UiModelCta.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Creator implements Parcelable.Creator<StubAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StubAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return StubAction.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StubAction[] newArray(int i) {
                return new StubAction[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private StubAction() {
        }
    }
}
