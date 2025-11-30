package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.composables.models.CallToActionModel;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureListItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/composables/FeatureItem;", "", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "title", "", "description", "cta", "Lcom/moneyfarm/ds/composables/models/CallToActionModel;", "<init>", "(Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/models/CallToActionModel;)V", "getIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getTitle", "()Ljava/lang/String;", "getDescription", "getCta", "()Lcom/moneyfarm/ds/composables/models/CallToActionModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class FeatureItem {
    public static final int $stable = 0;
    private final CallToActionModel cta;
    private final String description;
    private final IIcon icon;
    private final String title;

    public static /* synthetic */ FeatureItem copy$default(FeatureItem featureItem, IIcon iIcon, String str, String str2, CallToActionModel callToActionModel, int i, Object obj) {
        if ((i & 1) != 0) {
            iIcon = featureItem.icon;
        }
        if ((i & 2) != 0) {
            str = featureItem.title;
        }
        if ((i & 4) != 0) {
            str2 = featureItem.description;
        }
        if ((i & 8) != 0) {
            callToActionModel = featureItem.cta;
        }
        return featureItem.copy(iIcon, str, str2, callToActionModel);
    }

    /* renamed from: component1, reason: from getter */
    public final IIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final CallToActionModel getCta() {
        return this.cta;
    }

    public final FeatureItem copy(IIcon icon, String title, String description, CallToActionModel cta) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        return new FeatureItem(icon, title, description, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureItem)) {
            return false;
        }
        FeatureItem featureItem = (FeatureItem) other;
        return Intrinsics.areEqual(this.icon, featureItem.icon) && Intrinsics.areEqual(this.title, featureItem.title) && Intrinsics.areEqual(this.description, featureItem.description) && Intrinsics.areEqual(this.cta, featureItem.cta);
    }

    public int hashCode() {
        int hashCode = ((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        CallToActionModel callToActionModel = this.cta;
        return hashCode + (callToActionModel == null ? 0 : callToActionModel.hashCode());
    }

    public String toString() {
        return "FeatureItem(icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + ", cta=" + this.cta + ")";
    }

    public FeatureItem(IIcon icon, String title, String description, CallToActionModel callToActionModel) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.icon = icon;
        this.title = title;
        this.description = description;
        this.cta = callToActionModel;
    }

    public /* synthetic */ FeatureItem(IIcon iIcon, String str, String str2, CallToActionModel callToActionModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iIcon, str, str2, (i & 8) != 0 ? null : callToActionModel);
    }

    public final CallToActionModel getCta() {
        return this.cta;
    }

    public final String getDescription() {
        return this.description;
    }

    public final IIcon getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }
}
