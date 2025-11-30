package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubSectionTitleRow.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/SubSectionTitleRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "title", "", "cta", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "infoIcon", "Lcom/moneyfarm/ds/IconInterface;", "infoCallback", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;Lcom/moneyfarm/ds/IconInterface;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getCta", "()Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "getInfoIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getInfoCallback", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class SubSectionTitleRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final UiModelLinkSimpleCta cta;
    private final Function1<View, Unit> infoCallback;
    private final IconInterface infoIcon;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubSectionTitleRow copy$default(SubSectionTitleRow subSectionTitleRow, String str, UiModelLinkSimpleCta uiModelLinkSimpleCta, IconInterface iconInterface, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subSectionTitleRow.title;
        }
        if ((i & 2) != 0) {
            uiModelLinkSimpleCta = subSectionTitleRow.cta;
        }
        if ((i & 4) != 0) {
            iconInterface = subSectionTitleRow.infoIcon;
        }
        if ((i & 8) != 0) {
            function1 = subSectionTitleRow.infoCallback;
        }
        return subSectionTitleRow.copy(str, uiModelLinkSimpleCta, iconInterface, function1);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final UiModelLinkSimpleCta getCta() {
        return this.cta;
    }

    /* renamed from: component3, reason: from getter */
    public final IconInterface getInfoIcon() {
        return this.infoIcon;
    }

    public final Function1<View, Unit> component4() {
        return this.infoCallback;
    }

    public final SubSectionTitleRow copy(String title, UiModelLinkSimpleCta cta, IconInterface infoIcon, Function1<? super View, Unit> infoCallback) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new SubSectionTitleRow(title, cta, infoIcon, infoCallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubSectionTitleRow)) {
            return false;
        }
        SubSectionTitleRow subSectionTitleRow = (SubSectionTitleRow) other;
        return Intrinsics.areEqual(this.title, subSectionTitleRow.title) && Intrinsics.areEqual(this.cta, subSectionTitleRow.cta) && Intrinsics.areEqual(this.infoIcon, subSectionTitleRow.infoIcon) && Intrinsics.areEqual(this.infoCallback, subSectionTitleRow.infoCallback);
    }

    public int hashCode() {
        int hashCode = this.title.hashCode() * 31;
        UiModelLinkSimpleCta uiModelLinkSimpleCta = this.cta;
        int hashCode2 = (hashCode + (uiModelLinkSimpleCta == null ? 0 : uiModelLinkSimpleCta.hashCode())) * 31;
        IconInterface iconInterface = this.infoIcon;
        int hashCode3 = (hashCode2 + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
        Function1<View, Unit> function1 = this.infoCallback;
        return hashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "SubSectionTitleRow(title=" + this.title + ", cta=" + this.cta + ", infoIcon=" + this.infoIcon + ", infoCallback=" + this.infoCallback + ")";
    }

    public /* synthetic */ SubSectionTitleRow(String str, UiModelLinkSimpleCta uiModelLinkSimpleCta, IconInterface iconInterface, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : uiModelLinkSimpleCta, (i & 4) != 0 ? null : iconInterface, (i & 8) != 0 ? null : function1);
    }

    public final UiModelLinkSimpleCta getCta() {
        return this.cta;
    }

    public final Function1<View, Unit> getInfoCallback() {
        return this.infoCallback;
    }

    public final IconInterface getInfoIcon() {
        return this.infoIcon;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SubSectionTitleRow(String title, UiModelLinkSimpleCta uiModelLinkSimpleCta, IconInterface iconInterface, Function1<? super View, Unit> function1) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.cta = uiModelLinkSimpleCta;
        this.infoIcon = iconInterface;
        this.infoCallback = function1;
    }
}
