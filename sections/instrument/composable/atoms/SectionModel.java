package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InformationBoxSectionComponent.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel;", "", "sectionTitle", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "getSectionTitle", "()Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "titleBox", "", "getTitleBox", "()Ljava/lang/String;", "titleCta", "Lkotlin/Function0;", "", "getTitleCta", "()Lkotlin/jvm/functions/Function0;", "Title", "Text", "Segmented", "Grid", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Grid;", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Segmented;", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Text;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface SectionModel {
    Title getSectionTitle();

    /* compiled from: InformationBoxSectionComponent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "", "titleBox", "", "titleCta", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitleBox", "()Ljava/lang/String;", "getTitleCta", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Title {
        public static final int $stable = 0;
        private final String titleBox;
        private final Function0<Unit> titleCta;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Title copy$default(Title title, String str, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = title.titleBox;
            }
            if ((i & 2) != 0) {
                function0 = title.titleCta;
            }
            return title.copy(str, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitleBox() {
            return this.titleBox;
        }

        public final Function0<Unit> component2() {
            return this.titleCta;
        }

        public final Title copy(String titleBox, Function0<Unit> titleCta) {
            Intrinsics.checkNotNullParameter(titleBox, "titleBox");
            return new Title(titleBox, titleCta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.areEqual(this.titleBox, title.titleBox) && Intrinsics.areEqual(this.titleCta, title.titleCta);
        }

        public int hashCode() {
            int hashCode = this.titleBox.hashCode() * 31;
            Function0<Unit> function0 = this.titleCta;
            return hashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public String toString() {
            return "Title(titleBox=" + this.titleBox + ", titleCta=" + this.titleCta + ")";
        }

        public Title(String titleBox, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(titleBox, "titleBox");
            this.titleBox = titleBox;
            this.titleCta = function0;
        }

        public /* synthetic */ Title(String str, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : function0);
        }

        public final String getTitleBox() {
            return this.titleBox;
        }

        public final Function0<Unit> getTitleCta() {
            return this.titleCta;
        }
    }

    /* compiled from: InformationBoxSectionComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static String getTitleBox(SectionModel sectionModel) {
            return SectionModel.super.getTitleBox();
        }

        @Deprecated
        public static Function0<Unit> getTitleCta(SectionModel sectionModel) {
            return SectionModel.super.getTitleCta();
        }
    }

    default String getTitleBox() {
        return getSectionTitle().getTitleBox();
    }

    default Function0<Unit> getTitleCta() {
        return getSectionTitle().getTitleCta();
    }

    /* compiled from: InformationBoxSectionComponent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Text;", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel;", "sectionTitle", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "text", "", "maxLines", "", "<init>", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;Ljava/lang/String;I)V", "getSectionTitle", "()Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "getText", "()Ljava/lang/String;", "getMaxLines", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Text implements SectionModel {
        public static final int $stable = 0;
        private final int maxLines;
        private final Title sectionTitle;
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, Title title, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                title = text.sectionTitle;
            }
            if ((i2 & 2) != 0) {
                str = text.text;
            }
            if ((i2 & 4) != 0) {
                i = text.maxLines;
            }
            return text.copy(title, str, i);
        }

        /* renamed from: component1, reason: from getter */
        public final Title getSectionTitle() {
            return this.sectionTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component3, reason: from getter */
        public final int getMaxLines() {
            return this.maxLines;
        }

        public final Text copy(Title sectionTitle, String text, int maxLines) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(sectionTitle, text, maxLines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.sectionTitle, text.sectionTitle) && Intrinsics.areEqual(this.text, text.text) && this.maxLines == text.maxLines;
        }

        public int hashCode() {
            return (((this.sectionTitle.hashCode() * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.maxLines);
        }

        public String toString() {
            return "Text(sectionTitle=" + this.sectionTitle + ", text=" + this.text + ", maxLines=" + this.maxLines + ")";
        }

        public Text(Title sectionTitle, String text, int i) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(text, "text");
            this.sectionTitle = sectionTitle;
            this.text = text;
            this.maxLines = i;
        }

        public final int getMaxLines() {
            return this.maxLines;
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public Title getSectionTitle() {
            return this.sectionTitle;
        }

        public final String getText() {
            return this.text;
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public String getTitleBox() {
            return super.getTitleBox();
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public Function0<Unit> getTitleCta() {
            return super.getTitleCta();
        }
    }

    /* compiled from: InformationBoxSectionComponent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\nHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Segmented;", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel;", "sectionTitle", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "segments", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/SegmentedInformationModel;", "expandable", "", "maxLines", "", "<init>", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;Ljava/util/List;ZI)V", "getSectionTitle", "()Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "getSegments", "()Ljava/util/List;", "getExpandable", "()Z", "getMaxLines", "()I", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Segmented implements SectionModel {
        public static final int $stable = 8;
        private final boolean expandable;
        private final int maxLines;
        private final Title sectionTitle;
        private final List<SegmentedInformationModel> segments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Segmented copy$default(Segmented segmented, Title title, List list, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                title = segmented.sectionTitle;
            }
            if ((i2 & 2) != 0) {
                list = segmented.segments;
            }
            if ((i2 & 4) != 0) {
                z = segmented.expandable;
            }
            if ((i2 & 8) != 0) {
                i = segmented.maxLines;
            }
            return segmented.copy(title, list, z, i);
        }

        /* renamed from: component1, reason: from getter */
        public final Title getSectionTitle() {
            return this.sectionTitle;
        }

        public final List<SegmentedInformationModel> component2() {
            return this.segments;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getExpandable() {
            return this.expandable;
        }

        /* renamed from: component4, reason: from getter */
        public final int getMaxLines() {
            return this.maxLines;
        }

        public final Segmented copy(Title sectionTitle, List<SegmentedInformationModel> segments, boolean expandable, int maxLines) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(segments, "segments");
            return new Segmented(sectionTitle, segments, expandable, maxLines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Segmented)) {
                return false;
            }
            Segmented segmented = (Segmented) other;
            return Intrinsics.areEqual(this.sectionTitle, segmented.sectionTitle) && Intrinsics.areEqual(this.segments, segmented.segments) && this.expandable == segmented.expandable && this.maxLines == segmented.maxLines;
        }

        public int hashCode() {
            return (((((this.sectionTitle.hashCode() * 31) + this.segments.hashCode()) * 31) + Boolean.hashCode(this.expandable)) * 31) + Integer.hashCode(this.maxLines);
        }

        public String toString() {
            return "Segmented(sectionTitle=" + this.sectionTitle + ", segments=" + this.segments + ", expandable=" + this.expandable + ", maxLines=" + this.maxLines + ")";
        }

        public Segmented(Title sectionTitle, List<SegmentedInformationModel> segments, boolean z, int i) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(segments, "segments");
            this.sectionTitle = sectionTitle;
            this.segments = segments;
            this.expandable = z;
            this.maxLines = i;
        }

        public /* synthetic */ Segmented(Title title, List list, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(title, list, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? 2 : i);
        }

        public final boolean getExpandable() {
            return this.expandable;
        }

        public final int getMaxLines() {
            return this.maxLines;
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public Title getSectionTitle() {
            return this.sectionTitle;
        }

        public final List<SegmentedInformationModel> getSegments() {
            return this.segments;
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public String getTitleBox() {
            return super.getTitleBox();
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public Function0<Unit> getTitleCta() {
            return super.getTitleCta();
        }
    }

    /* compiled from: InformationBoxSectionComponent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\nHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Grid;", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel;", "sectionTitle", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "grid", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "expandable", "", "maxLines", "", "<init>", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;Ljava/util/List;ZI)V", "getSectionTitle", "()Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Title;", "getGrid", "()Ljava/util/List;", "getExpandable", "()Z", "getMaxLines", "()I", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Grid implements SectionModel {
        public static final int $stable = 8;
        private final boolean expandable;
        private final List<InfoBoxItemModel> grid;
        private final int maxLines;
        private final Title sectionTitle;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Grid copy$default(Grid grid, Title title, List list, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                title = grid.sectionTitle;
            }
            if ((i2 & 2) != 0) {
                list = grid.grid;
            }
            if ((i2 & 4) != 0) {
                z = grid.expandable;
            }
            if ((i2 & 8) != 0) {
                i = grid.maxLines;
            }
            return grid.copy(title, list, z, i);
        }

        /* renamed from: component1, reason: from getter */
        public final Title getSectionTitle() {
            return this.sectionTitle;
        }

        public final List<InfoBoxItemModel> component2() {
            return this.grid;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getExpandable() {
            return this.expandable;
        }

        /* renamed from: component4, reason: from getter */
        public final int getMaxLines() {
            return this.maxLines;
        }

        public final Grid copy(Title sectionTitle, List<InfoBoxItemModel> grid, boolean expandable, int maxLines) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(grid, "grid");
            return new Grid(sectionTitle, grid, expandable, maxLines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Grid)) {
                return false;
            }
            Grid grid = (Grid) other;
            return Intrinsics.areEqual(this.sectionTitle, grid.sectionTitle) && Intrinsics.areEqual(this.grid, grid.grid) && this.expandable == grid.expandable && this.maxLines == grid.maxLines;
        }

        public int hashCode() {
            return (((((this.sectionTitle.hashCode() * 31) + this.grid.hashCode()) * 31) + Boolean.hashCode(this.expandable)) * 31) + Integer.hashCode(this.maxLines);
        }

        public String toString() {
            return "Grid(sectionTitle=" + this.sectionTitle + ", grid=" + this.grid + ", expandable=" + this.expandable + ", maxLines=" + this.maxLines + ")";
        }

        public Grid(Title sectionTitle, List<InfoBoxItemModel> grid, boolean z, int i) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(grid, "grid");
            this.sectionTitle = sectionTitle;
            this.grid = grid;
            this.expandable = z;
            this.maxLines = i;
        }

        public /* synthetic */ Grid(Title title, List list, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(title, list, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? 2 : i);
        }

        public final boolean getExpandable() {
            return this.expandable;
        }

        public final List<InfoBoxItemModel> getGrid() {
            return this.grid;
        }

        public final int getMaxLines() {
            return this.maxLines;
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public Title getSectionTitle() {
            return this.sectionTitle;
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public String getTitleBox() {
            return super.getTitleBox();
        }

        @Override // com.moneyfarm.sections.instrument.composable.atoms.SectionModel
        public Function0<Unit> getTitleCta() {
            return super.getTitleCta();
        }
    }
}
