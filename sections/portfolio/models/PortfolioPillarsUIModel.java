package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.FeatureList;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPillarsUIModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J4\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", "", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "descriptionKey", "features", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescriptionKey-JxLJQgU", "getFeatures", "()Ljava/util/List;", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "copy", "copy-wzxnaSQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioPillarsUIModel {
    public static final int $stable = 8;
    private final String descriptionKey;
    private final List<FeatureList.Item> features;
    private final String titleKey;

    public /* synthetic */ PortfolioPillarsUIModel(String str, String str2, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: copy-wzxnaSQ$default, reason: not valid java name */
    public static /* synthetic */ PortfolioPillarsUIModel m20339copywzxnaSQ$default(PortfolioPillarsUIModel portfolioPillarsUIModel, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioPillarsUIModel.titleKey;
        }
        if ((i & 2) != 0) {
            str2 = portfolioPillarsUIModel.descriptionKey;
        }
        if ((i & 4) != 0) {
            list = portfolioPillarsUIModel.features;
        }
        return portfolioPillarsUIModel.m20342copywzxnaSQ(str, str2, list);
    }

    /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final List<FeatureList.Item> component3() {
        return this.features;
    }

    /* renamed from: copy-wzxnaSQ, reason: not valid java name */
    public final PortfolioPillarsUIModel m20342copywzxnaSQ(String titleKey, String descriptionKey, List<FeatureList.Item> features) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(features, "features");
        return new PortfolioPillarsUIModel(titleKey, descriptionKey, features, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioPillarsUIModel)) {
            return false;
        }
        PortfolioPillarsUIModel portfolioPillarsUIModel = (PortfolioPillarsUIModel) other;
        return MfSSmithersKey.m12706equalsimpl0(this.titleKey, portfolioPillarsUIModel.titleKey) && MfSSmithersKey.m12706equalsimpl0(this.descriptionKey, portfolioPillarsUIModel.descriptionKey) && Intrinsics.areEqual(this.features, portfolioPillarsUIModel.features);
    }

    public int hashCode() {
        return (((MfSSmithersKey.m12707hashCodeimpl(this.titleKey) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.descriptionKey)) * 31) + this.features.hashCode();
    }

    public String toString() {
        return "PortfolioPillarsUIModel(titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", descriptionKey=" + MfSSmithersKey.m12708toStringimpl(this.descriptionKey) + ", features=" + this.features + ")";
    }

    private PortfolioPillarsUIModel(String titleKey, String descriptionKey, List<FeatureList.Item> features) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(features, "features");
        this.titleKey = titleKey;
        this.descriptionKey = descriptionKey;
        this.features = features;
    }

    /* renamed from: getDescriptionKey-JxLJQgU, reason: not valid java name */
    public final String m20343getDescriptionKeyJxLJQgU() {
        return this.descriptionKey;
    }

    public final List<FeatureList.Item> getFeatures() {
        return this.features;
    }

    /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
    public final String m20344getTitleKeyJxLJQgU() {
        return this.titleKey;
    }
}
