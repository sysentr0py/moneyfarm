package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionDetailedRow.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003Jd\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/SelectionDetailedRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "title", "", "text", "textStyle", "", "footer", "illustration", "Lcom/moneyfarm/ds/components/models/Illustration;", "tags", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/moneyfarm/ds/components/models/Illustration;Ljava/util/List;Landroid/view/View$OnClickListener;)V", "getTitle", "()Ljava/lang/String;", "getText", "getTextStyle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFooter", "getIllustration", "()Lcom/moneyfarm/ds/components/models/Illustration;", "getTags", "()Ljava/util/List;", "getListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/moneyfarm/ds/components/models/Illustration;Ljava/util/List;Landroid/view/View$OnClickListener;)Lcom/moneyfarm/sections/dashboard/shared/models/SelectionDetailedRow;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class SelectionDetailedRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final String footer;
    private final Illustration illustration;
    private final View.OnClickListener listener;
    private final List<UiModelTag> tags;
    private final String text;
    private final Integer textStyle;
    private final String title;

    public static /* synthetic */ SelectionDetailedRow copy$default(SelectionDetailedRow selectionDetailedRow, String str, String str2, Integer num, String str3, Illustration illustration, List list, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selectionDetailedRow.title;
        }
        if ((i & 2) != 0) {
            str2 = selectionDetailedRow.text;
        }
        if ((i & 4) != 0) {
            num = selectionDetailedRow.textStyle;
        }
        if ((i & 8) != 0) {
            str3 = selectionDetailedRow.footer;
        }
        if ((i & 16) != 0) {
            illustration = selectionDetailedRow.illustration;
        }
        if ((i & 32) != 0) {
            list = selectionDetailedRow.tags;
        }
        if ((i & 64) != 0) {
            onClickListener = selectionDetailedRow.listener;
        }
        List list2 = list;
        View.OnClickListener onClickListener2 = onClickListener;
        Illustration illustration2 = illustration;
        Integer num2 = num;
        return selectionDetailedRow.copy(str, str2, num2, str3, illustration2, list2, onClickListener2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getTextStyle() {
        return this.textStyle;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    /* renamed from: component5, reason: from getter */
    public final Illustration getIllustration() {
        return this.illustration;
    }

    public final List<UiModelTag> component6() {
        return this.tags;
    }

    /* renamed from: component7, reason: from getter */
    public final View.OnClickListener getListener() {
        return this.listener;
    }

    public final SelectionDetailedRow copy(String title, String text, Integer textStyle, String footer, Illustration illustration, List<UiModelTag> tags, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new SelectionDetailedRow(title, text, textStyle, footer, illustration, tags, listener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionDetailedRow)) {
            return false;
        }
        SelectionDetailedRow selectionDetailedRow = (SelectionDetailedRow) other;
        return Intrinsics.areEqual(this.title, selectionDetailedRow.title) && Intrinsics.areEqual(this.text, selectionDetailedRow.text) && Intrinsics.areEqual(this.textStyle, selectionDetailedRow.textStyle) && Intrinsics.areEqual(this.footer, selectionDetailedRow.footer) && Intrinsics.areEqual(this.illustration, selectionDetailedRow.illustration) && Intrinsics.areEqual(this.tags, selectionDetailedRow.tags) && Intrinsics.areEqual(this.listener, selectionDetailedRow.listener);
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.textStyle;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.footer;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Illustration illustration = this.illustration;
        return ((((hashCode4 + (illustration != null ? illustration.hashCode() : 0)) * 31) + this.tags.hashCode()) * 31) + this.listener.hashCode();
    }

    public String toString() {
        return "SelectionDetailedRow(title=" + this.title + ", text=" + this.text + ", textStyle=" + this.textStyle + ", footer=" + this.footer + ", illustration=" + this.illustration + ", tags=" + this.tags + ", listener=" + this.listener + ")";
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ SelectionDetailedRow(String str, String str2, Integer num, String str3, Illustration illustration, List list, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? Integer.valueOf(R.style.Body2) : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : illustration, (i & 32) != 0 ? CollectionsKt.emptyList() : list, onClickListener);
    }

    public final Integer getTextStyle() {
        return this.textStyle;
    }

    public final String getFooter() {
        return this.footer;
    }

    public final Illustration getIllustration() {
        return this.illustration;
    }

    public final List<UiModelTag> getTags() {
        return this.tags;
    }

    public final View.OnClickListener getListener() {
        return this.listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedRow(String str, String str2, Integer num, String str3, Illustration illustration, List<UiModelTag> tags, View.OnClickListener listener) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.title = str;
        this.text = str2;
        this.textStyle = num;
        this.footer = str3;
        this.illustration = illustration;
        this.tags = tags;
        this.listener = listener;
    }
}
