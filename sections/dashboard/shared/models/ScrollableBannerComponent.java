package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollableBanner.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBannerComponent;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "scrollableBanners", "", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "<init>", "(Ljava/util/List;)V", "getScrollableBanners", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ScrollableBannerComponent extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final List<ScrollableBanner> scrollableBanners;

    /* JADX WARN: Multi-variable type inference failed */
    public ScrollableBannerComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScrollableBannerComponent copy$default(ScrollableBannerComponent scrollableBannerComponent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = scrollableBannerComponent.scrollableBanners;
        }
        return scrollableBannerComponent.copy(list);
    }

    public final List<ScrollableBanner> component1() {
        return this.scrollableBanners;
    }

    public final ScrollableBannerComponent copy(List<? extends ScrollableBanner> scrollableBanners) {
        Intrinsics.checkNotNullParameter(scrollableBanners, "scrollableBanners");
        return new ScrollableBannerComponent(scrollableBanners);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScrollableBannerComponent) && Intrinsics.areEqual(this.scrollableBanners, ((ScrollableBannerComponent) other).scrollableBanners);
    }

    public int hashCode() {
        return this.scrollableBanners.hashCode();
    }

    public String toString() {
        return "ScrollableBannerComponent(scrollableBanners=" + this.scrollableBanners + ")";
    }

    public /* synthetic */ ScrollableBannerComponent(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<ScrollableBanner> getScrollableBanners() {
        return this.scrollableBanners;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScrollableBannerComponent(List<? extends ScrollableBanner> scrollableBanners) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(scrollableBanners, "scrollableBanners");
        this.scrollableBanners = scrollableBanners;
    }
}
