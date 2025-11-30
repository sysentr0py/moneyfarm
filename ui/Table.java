package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.databinding.UiComponentTableBinding;
import com.moneyfarm.databinding.UiComponentTableSectionBinding;
import com.moneyfarm.databinding.UiComponentTableSectionEntryLabelValueDescBinding;
import com.moneyfarm.databinding.UiComponentTableSectionEntryLabelValueHighlightBinding;
import com.moneyfarm.databinding.UiComponentTableSectionEntryLinkBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Table.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/Table;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTableBinding;", "setup", "", "sections", "", "Lcom/moneyfarm/ui/Table$SectionModel;", "SectionModel", "Entry", "Section", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class Table extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentTableBinding binding;

    /* compiled from: Table.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/Table$Entry;", "", "Lcom/moneyfarm/ui/Table$SectionModel$LabelValue;", "Lcom/moneyfarm/ui/Table$SectionModel$LabelValueHighlight;", "Lcom/moneyfarm/ui/Table$SectionModel$Link;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface Entry {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Table(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Table(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Table(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTableBinding inflate = UiComponentTableBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ Table(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: Table.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ui/Table$SectionModel;", "", "title", "", "titleAlignment", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/ui/Table$Entry;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAlignment", "()I", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "LabelValue", "LabelValueHighlight", HttpHeaders.LINK, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class SectionModel {
        public static final int $stable = 8;
        private final List<Entry> entries;
        private final String title;
        private final int titleAlignment;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SectionModel copy$default(SectionModel sectionModel, String str, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sectionModel.title;
            }
            if ((i2 & 2) != 0) {
                i = sectionModel.titleAlignment;
            }
            if ((i2 & 4) != 0) {
                list = sectionModel.entries;
            }
            return sectionModel.copy(str, i, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTitleAlignment() {
            return this.titleAlignment;
        }

        public final List<Entry> component3() {
            return this.entries;
        }

        public final SectionModel copy(String title, int titleAlignment, List<? extends Entry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new SectionModel(title, titleAlignment, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionModel)) {
                return false;
            }
            SectionModel sectionModel = (SectionModel) other;
            return Intrinsics.areEqual(this.title, sectionModel.title) && this.titleAlignment == sectionModel.titleAlignment && Intrinsics.areEqual(this.entries, sectionModel.entries);
        }

        public int hashCode() {
            String str = this.title;
            return ((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.titleAlignment)) * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "SectionModel(title=" + this.title + ", titleAlignment=" + this.titleAlignment + ", entries=" + this.entries + ")";
        }

        /* compiled from: Table.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/Table$SectionModel$LabelValue;", "Lcom/moneyfarm/ui/Table$Entry;", "label", "", "value", "", "description", "infoIconClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getValue", "()Ljava/lang/CharSequence;", "getDescription", "getInfoIconClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class LabelValue implements Entry {
            public static final int $stable = 8;
            private final String description;
            private final View.OnClickListener infoIconClickListener;
            private final String label;
            private final CharSequence value;

            public static /* synthetic */ LabelValue copy$default(LabelValue labelValue, String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = labelValue.label;
                }
                if ((i & 2) != 0) {
                    charSequence = labelValue.value;
                }
                if ((i & 4) != 0) {
                    str2 = labelValue.description;
                }
                if ((i & 8) != 0) {
                    onClickListener = labelValue.infoIconClickListener;
                }
                return labelValue.copy(str, charSequence, str2, onClickListener);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final CharSequence getValue() {
                return this.value;
            }

            /* renamed from: component3, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* renamed from: component4, reason: from getter */
            public final View.OnClickListener getInfoIconClickListener() {
                return this.infoIconClickListener;
            }

            public final LabelValue copy(String label, CharSequence value, String description, View.OnClickListener infoIconClickListener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                return new LabelValue(label, value, description, infoIconClickListener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LabelValue)) {
                    return false;
                }
                LabelValue labelValue = (LabelValue) other;
                return Intrinsics.areEqual(this.label, labelValue.label) && Intrinsics.areEqual(this.value, labelValue.value) && Intrinsics.areEqual(this.description, labelValue.description) && Intrinsics.areEqual(this.infoIconClickListener, labelValue.infoIconClickListener);
            }

            public int hashCode() {
                int hashCode = ((this.label.hashCode() * 31) + this.value.hashCode()) * 31;
                String str = this.description;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                View.OnClickListener onClickListener = this.infoIconClickListener;
                return hashCode2 + (onClickListener != null ? onClickListener.hashCode() : 0);
            }

            public String toString() {
                String str = this.label;
                CharSequence charSequence = this.value;
                return "LabelValue(label=" + str + ", value=" + ((Object) charSequence) + ", description=" + this.description + ", infoIconClickListener=" + this.infoIconClickListener + ")";
            }

            public LabelValue(String label, CharSequence value, String str, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                this.label = label;
                this.value = value;
                this.description = str;
                this.infoIconClickListener = onClickListener;
            }

            public /* synthetic */ LabelValue(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, charSequence, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : onClickListener);
            }

            public final String getDescription() {
                return this.description;
            }

            public final View.OnClickListener getInfoIconClickListener() {
                return this.infoIconClickListener;
            }

            public final String getLabel() {
                return this.label;
            }

            public final CharSequence getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SectionModel(String str, int i, List<? extends Entry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.title = str;
            this.titleAlignment = i;
            this.entries = entries;
        }

        public /* synthetic */ SectionModel(String str, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? 1 : i, list);
        }

        public final List<Entry> getEntries() {
            return this.entries;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTitleAlignment() {
            return this.titleAlignment;
        }

        /* compiled from: Table.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/Table$SectionModel$LabelValueHighlight;", "Lcom/moneyfarm/ui/Table$Entry;", "label", "", "value", "infoIconClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getValue", "getInfoIconClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class LabelValueHighlight implements Entry {
            public static final int $stable = 8;
            private final View.OnClickListener infoIconClickListener;
            private final String label;
            private final String value;

            public static /* synthetic */ LabelValueHighlight copy$default(LabelValueHighlight labelValueHighlight, String str, String str2, View.OnClickListener onClickListener, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = labelValueHighlight.label;
                }
                if ((i & 2) != 0) {
                    str2 = labelValueHighlight.value;
                }
                if ((i & 4) != 0) {
                    onClickListener = labelValueHighlight.infoIconClickListener;
                }
                return labelValueHighlight.copy(str, str2, onClickListener);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            /* renamed from: component3, reason: from getter */
            public final View.OnClickListener getInfoIconClickListener() {
                return this.infoIconClickListener;
            }

            public final LabelValueHighlight copy(String label, String value, View.OnClickListener infoIconClickListener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                return new LabelValueHighlight(label, value, infoIconClickListener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LabelValueHighlight)) {
                    return false;
                }
                LabelValueHighlight labelValueHighlight = (LabelValueHighlight) other;
                return Intrinsics.areEqual(this.label, labelValueHighlight.label) && Intrinsics.areEqual(this.value, labelValueHighlight.value) && Intrinsics.areEqual(this.infoIconClickListener, labelValueHighlight.infoIconClickListener);
            }

            public int hashCode() {
                int hashCode = ((this.label.hashCode() * 31) + this.value.hashCode()) * 31;
                View.OnClickListener onClickListener = this.infoIconClickListener;
                return hashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
            }

            public String toString() {
                return "LabelValueHighlight(label=" + this.label + ", value=" + this.value + ", infoIconClickListener=" + this.infoIconClickListener + ")";
            }

            public LabelValueHighlight(String label, String value, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                this.label = label;
                this.value = value;
                this.infoIconClickListener = onClickListener;
            }

            public /* synthetic */ LabelValueHighlight(String str, String str2, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : onClickListener);
            }

            public final View.OnClickListener getInfoIconClickListener() {
                return this.infoIconClickListener;
            }

            public final String getLabel() {
                return this.label;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* compiled from: Table.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/Table$SectionModel$Link;", "Lcom/moneyfarm/ui/Table$Entry;", "label", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Link implements Entry {
            public static final int $stable = 8;
            private final String label;
            private final View.OnClickListener onClickListener;

            public static /* synthetic */ Link copy$default(Link link, String str, View.OnClickListener onClickListener, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = link.label;
                }
                if ((i & 2) != 0) {
                    onClickListener = link.onClickListener;
                }
                return link.copy(str, onClickListener);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final View.OnClickListener getOnClickListener() {
                return this.onClickListener;
            }

            public final Link copy(String label, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                return new Link(label, onClickListener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Link)) {
                    return false;
                }
                Link link = (Link) other;
                return Intrinsics.areEqual(this.label, link.label) && Intrinsics.areEqual(this.onClickListener, link.onClickListener);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.onClickListener.hashCode();
            }

            public String toString() {
                return "Link(label=" + this.label + ", onClickListener=" + this.onClickListener + ")";
            }

            public Link(String label, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                this.label = label;
                this.onClickListener = onClickListener;
            }

            public final String getLabel() {
                return this.label;
            }

            public final View.OnClickListener getOnClickListener() {
                return this.onClickListener;
            }
        }
    }

    public final void setup(List<SectionModel> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        LinearLayout linearLayout = this.binding.uiComponentTable;
        linearLayout.removeAllViews();
        for (SectionModel sectionModel : sections) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.addView(new Section(context, null, 0, 6, null).setup(sectionModel));
        }
    }

    /* compiled from: Table.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/Table$Section;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTableSectionBinding;", "setup", "section", "Lcom/moneyfarm/ui/Table$SectionModel;", "LabelValueView", "LabelValueHighlightView", "LinkView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private static final class Section extends FrameLayout {
        private final UiComponentTableSectionBinding binding;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Section(Context context) {
            this(context, null, 0, 6, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Section(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0, 4, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Section(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
            UiComponentTableSectionBinding inflate = UiComponentTableSectionBinding.inflate(LayoutInflater.from(context), this, true);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
        }

        public /* synthetic */ Section(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        }

        public final Section setup(SectionModel section) {
            FrameLayout upVar;
            Intrinsics.checkNotNullParameter(section, "section");
            UiComponentTableSectionBinding uiComponentTableSectionBinding = this.binding;
            TextView textView = uiComponentTableSectionBinding.uiComponentTableSectionTitle;
            textView.setTextAlignment(section.getTitleAlignment());
            Intrinsics.checkNotNull(textView);
            DSExtensionsKt.setTextAndHideIfEmpty(textView, section.getTitle());
            LinearLayout linearLayout = uiComponentTableSectionBinding.uiComponentTableSectionEntries;
            linearLayout.removeAllViews();
            for (Entry entry : section.getEntries()) {
                if (entry instanceof SectionModel.LabelValue) {
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    upVar = new LabelValueView(context, null, 0, 6, null).setup((SectionModel.LabelValue) entry);
                } else if (entry instanceof SectionModel.LabelValueHighlight) {
                    Context context2 = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    upVar = new LabelValueHighlightView(context2, null, 0, 6, null).setup((SectionModel.LabelValueHighlight) entry);
                } else {
                    if (!(entry instanceof SectionModel.Link)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Context context3 = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    upVar = new LinkView(context3, null, 0, 6, null).setup((SectionModel.Link) entry);
                }
                linearLayout.addView(upVar);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Table.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ui/Table$Section$LabelValueView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTableSectionEntryLabelValueDescBinding;", "setup", "entry", "Lcom/moneyfarm/ui/Table$SectionModel$LabelValue;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class LabelValueView extends FrameLayout {
            private final UiComponentTableSectionEntryLabelValueDescBinding binding;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LabelValueView(Context context) {
                this(context, null, 0, 6, null);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LabelValueView(Context context, AttributeSet attributeSet) {
                this(context, attributeSet, 0, 4, null);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LabelValueView(Context context, AttributeSet attributeSet, int i) {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                UiComponentTableSectionEntryLabelValueDescBinding inflate = UiComponentTableSectionEntryLabelValueDescBinding.inflate(LayoutInflater.from(context), this, true);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                this.binding = inflate;
            }

            public /* synthetic */ LabelValueView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
            }

            public final LabelValueView setup(SectionModel.LabelValue entry) {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(entry, "entry");
                UiComponentTableSectionEntryLabelValueDescBinding uiComponentTableSectionEntryLabelValueDescBinding = this.binding;
                View.OnClickListener infoIconClickListener = entry.getInfoIconClickListener();
                if (infoIconClickListener != null) {
                    uiComponentTableSectionEntryLabelValueDescBinding.uiComponentTableSectionEntry.setOnClickListener(infoIconClickListener);
                } else {
                    infoIconClickListener = null;
                }
                boolean z = infoIconClickListener != null;
                TextView textView = uiComponentTableSectionEntryLabelValueDescBinding.uiComponentTableSectionEntryLabel;
                textView.setText(entry.getLabel());
                if (z) {
                    HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    drawable = icon.drawable(context, 13, 0, R.color.AccentBasePrimaryLight);
                } else {
                    drawable = null;
                }
                textView.setCompoundDrawables(null, null, drawable, null);
                TextView uiComponentTableSectionEntryDesc = uiComponentTableSectionEntryLabelValueDescBinding.uiComponentTableSectionEntryDesc;
                Intrinsics.checkNotNullExpressionValue(uiComponentTableSectionEntryDesc, "uiComponentTableSectionEntryDesc");
                DSExtensionsKt.setTextAndHideIfEmpty(uiComponentTableSectionEntryDesc, entry.getDescription());
                uiComponentTableSectionEntryLabelValueDescBinding.uiComponentTableSectionEntryValue.setText(entry.getValue());
                uiComponentTableSectionEntryLabelValueDescBinding.uiComponentTableSectionEntry.setClickable(z);
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Table.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ui/Table$Section$LabelValueHighlightView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTableSectionEntryLabelValueHighlightBinding;", "setup", "entry", "Lcom/moneyfarm/ui/Table$SectionModel$LabelValueHighlight;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class LabelValueHighlightView extends FrameLayout {
            private final UiComponentTableSectionEntryLabelValueHighlightBinding binding;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LabelValueHighlightView(Context context) {
                this(context, null, 0, 6, null);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LabelValueHighlightView(Context context, AttributeSet attributeSet) {
                this(context, attributeSet, 0, 4, null);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LabelValueHighlightView(Context context, AttributeSet attributeSet, int i) {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                UiComponentTableSectionEntryLabelValueHighlightBinding inflate = UiComponentTableSectionEntryLabelValueHighlightBinding.inflate(LayoutInflater.from(context), this, true);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                this.binding = inflate;
            }

            public /* synthetic */ LabelValueHighlightView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
            }

            public final LabelValueHighlightView setup(SectionModel.LabelValueHighlight entry) {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(entry, "entry");
                UiComponentTableSectionEntryLabelValueHighlightBinding uiComponentTableSectionEntryLabelValueHighlightBinding = this.binding;
                View.OnClickListener infoIconClickListener = entry.getInfoIconClickListener();
                if (infoIconClickListener != null) {
                    uiComponentTableSectionEntryLabelValueHighlightBinding.uiComponentTableSectionEntry.setOnClickListener(infoIconClickListener);
                } else {
                    infoIconClickListener = null;
                }
                boolean z = infoIconClickListener != null;
                TextView textView = uiComponentTableSectionEntryLabelValueHighlightBinding.uiComponentTableSectionEntryLabel;
                textView.setText(entry.getLabel());
                if (z) {
                    HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    drawable = icon.drawable(context, 13, 0, R.color.AccentBasePrimaryLight);
                } else {
                    drawable = null;
                }
                textView.setCompoundDrawables(null, null, drawable, null);
                uiComponentTableSectionEntryLabelValueHighlightBinding.uiComponentTableSectionEntryValue.setText(entry.getValue());
                uiComponentTableSectionEntryLabelValueHighlightBinding.uiComponentTableSectionEntry.setClickable(z);
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Table.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ui/Table$Section$LinkView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTableSectionEntryLinkBinding;", "setup", "entry", "Lcom/moneyfarm/ui/Table$SectionModel$Link;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class LinkView extends FrameLayout {
            private final UiComponentTableSectionEntryLinkBinding binding;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LinkView(Context context) {
                this(context, null, 0, 6, null);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LinkView(Context context, AttributeSet attributeSet) {
                this(context, attributeSet, 0, 4, null);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LinkView(Context context, AttributeSet attributeSet, int i) {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                UiComponentTableSectionEntryLinkBinding inflate = UiComponentTableSectionEntryLinkBinding.inflate(LayoutInflater.from(context), this, true);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                this.binding = inflate;
            }

            public /* synthetic */ LinkView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
            }

            public final LinkView setup(SectionModel.Link entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                UiComponentTableSectionEntryLinkBinding uiComponentTableSectionEntryLinkBinding = this.binding;
                uiComponentTableSectionEntryLinkBinding.uiComponentTableSectionEntryLabel.setText(entry.getLabel());
                ImageView uiComponentTableSectionEntryIcon = uiComponentTableSectionEntryLinkBinding.uiComponentTableSectionEntryIcon;
                Intrinsics.checkNotNullExpressionValue(uiComponentTableSectionEntryIcon, "uiComponentTableSectionEntryIcon");
                DSExtensionsKt.setUniconsIconAndHideIfEmpty(uiComponentTableSectionEntryIcon, HugeIcons.INSTANCE.getIcon("link-square-02"), 16, 0, R.color.AccentBasePrimaryRegular);
                uiComponentTableSectionEntryLinkBinding.uiComponentTableSectionEntry.setOnClickListener(entry.getOnClickListener());
                return this;
            }
        }
    }
}
