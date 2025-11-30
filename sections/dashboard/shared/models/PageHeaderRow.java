package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PageHeaderRow.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u000bJ$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PageHeaderRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "subtitleKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "title", "", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "copy", "copy-uZEu5bQ", "(Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/dashboard/shared/models/PageHeaderRow;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PageHeaderRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final String subtitleKey;
    private final String titleKey;

    public /* synthetic */ PageHeaderRow(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
    private final String getTitleKey() {
        return this.titleKey;
    }

    /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
    private final String getSubtitleKey() {
        return this.subtitleKey;
    }

    /* renamed from: copy-uZEu5bQ$default, reason: not valid java name */
    public static /* synthetic */ PageHeaderRow m18596copyuZEu5bQ$default(PageHeaderRow pageHeaderRow, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageHeaderRow.titleKey;
        }
        if ((i & 2) != 0) {
            str2 = pageHeaderRow.subtitleKey;
        }
        return pageHeaderRow.m18597copyuZEu5bQ(str, str2);
    }

    /* renamed from: copy-uZEu5bQ, reason: not valid java name */
    public final PageHeaderRow m18597copyuZEu5bQ(String titleKey, String subtitleKey) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(subtitleKey, "subtitleKey");
        return new PageHeaderRow(titleKey, subtitleKey, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageHeaderRow)) {
            return false;
        }
        PageHeaderRow pageHeaderRow = (PageHeaderRow) other;
        return MfSSmithersKey.m12706equalsimpl0(this.titleKey, pageHeaderRow.titleKey) && MfSSmithersKey.m12706equalsimpl0(this.subtitleKey, pageHeaderRow.subtitleKey);
    }

    public int hashCode() {
        return (MfSSmithersKey.m12707hashCodeimpl(this.titleKey) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.subtitleKey);
    }

    public String toString() {
        return "PageHeaderRow(titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", subtitleKey=" + MfSSmithersKey.m12708toStringimpl(this.subtitleKey) + ")";
    }

    public /* synthetic */ PageHeaderRow(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MfSSmithersKey.INSTANCE.m13706getExplorePageHeaderTitleJxLJQgU() : str, (i & 2) != 0 ? MfSSmithersKey.INSTANCE.m13705getExplorePageHeaderSubtitleJxLJQgU() : str2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PageHeaderRow(String titleKey, String subtitleKey) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(subtitleKey, "subtitleKey");
        this.titleKey = titleKey;
        this.subtitleKey = subtitleKey;
    }

    public final String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.titleKey, new MfSParam[0]);
    }

    public final String getSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(this.subtitleKey, new MfSParam[0]);
    }
}
