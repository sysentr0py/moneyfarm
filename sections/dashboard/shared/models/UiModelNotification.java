package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.models.NotificationType;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiModelNotification.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "label", "", "ctaLabel", "ctaListener", "Landroid/view/View$OnClickListener;", "cardListener", "<init>", "(Lcom/moneyfarm/ds/components/models/NotificationType;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "getType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getLabel", "()Ljava/lang/String;", "getCtaLabel", "getCtaListener", "()Landroid/view/View$OnClickListener;", "getCardListener", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiModelNotification {
    public static final int $stable = 8;
    private final View.OnClickListener cardListener;
    private final String ctaLabel;
    private final View.OnClickListener ctaListener;
    private final String label;
    private final NotificationType type;

    public static /* synthetic */ UiModelNotification copy$default(UiModelNotification uiModelNotification, NotificationType notificationType, String str, String str2, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i, Object obj) {
        if ((i & 1) != 0) {
            notificationType = uiModelNotification.type;
        }
        if ((i & 2) != 0) {
            str = uiModelNotification.label;
        }
        if ((i & 4) != 0) {
            str2 = uiModelNotification.ctaLabel;
        }
        if ((i & 8) != 0) {
            onClickListener = uiModelNotification.ctaListener;
        }
        if ((i & 16) != 0) {
            onClickListener2 = uiModelNotification.cardListener;
        }
        View.OnClickListener onClickListener3 = onClickListener2;
        String str3 = str2;
        return uiModelNotification.copy(notificationType, str, str3, onClickListener, onClickListener3);
    }

    /* renamed from: component1, reason: from getter */
    public final NotificationType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final View.OnClickListener getCtaListener() {
        return this.ctaListener;
    }

    /* renamed from: component5, reason: from getter */
    public final View.OnClickListener getCardListener() {
        return this.cardListener;
    }

    public final UiModelNotification copy(NotificationType type, String label, String ctaLabel, View.OnClickListener ctaListener, View.OnClickListener cardListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        return new UiModelNotification(type, label, ctaLabel, ctaListener, cardListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiModelNotification)) {
            return false;
        }
        UiModelNotification uiModelNotification = (UiModelNotification) other;
        return Intrinsics.areEqual(this.type, uiModelNotification.type) && Intrinsics.areEqual(this.label, uiModelNotification.label) && Intrinsics.areEqual(this.ctaLabel, uiModelNotification.ctaLabel) && Intrinsics.areEqual(this.ctaListener, uiModelNotification.ctaListener) && Intrinsics.areEqual(this.cardListener, uiModelNotification.cardListener);
    }

    public int hashCode() {
        int hashCode = ((this.type.hashCode() * 31) + this.label.hashCode()) * 31;
        String str = this.ctaLabel;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        View.OnClickListener onClickListener = this.ctaListener;
        int hashCode3 = (hashCode2 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        View.OnClickListener onClickListener2 = this.cardListener;
        return hashCode3 + (onClickListener2 != null ? onClickListener2.hashCode() : 0);
    }

    public String toString() {
        return "UiModelNotification(type=" + this.type + ", label=" + this.label + ", ctaLabel=" + this.ctaLabel + ", ctaListener=" + this.ctaListener + ", cardListener=" + this.cardListener + ")";
    }

    public UiModelNotification(NotificationType type, String label, String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        this.type = type;
        this.label = label;
        this.ctaLabel = str;
        this.ctaListener = onClickListener;
        this.cardListener = onClickListener2;
    }

    public /* synthetic */ UiModelNotification(NotificationType notificationType, String str, String str2, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationType, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : onClickListener, (i & 16) != 0 ? null : onClickListener2);
    }

    public final NotificationType getType() {
        return this.type;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final View.OnClickListener getCtaListener() {
        return this.ctaListener;
    }

    public final View.OnClickListener getCardListener() {
        return this.cardListener;
    }
}
