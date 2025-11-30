package com.moneyfarm.sections.guidedjourney.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.guidedjourney.shared.StepStyle;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiStep.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;", "", "StepWithInfo", "StepWithOptionList", "StepWithSummary", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithInfo;", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithOptionList;", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface UiStep {

    /* compiled from: UiStep.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithInfo;", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;", "id", "", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "title", "subtitle", "cta", "ctaCallback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "getTitle", "getSubtitle", "getCta", "getCtaCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class StepWithInfo implements UiStep {
        public static final int $stable = 0;
        private final String cta;
        private final Function0<Unit> ctaCallback;
        private final String id;
        private final StepStyle style;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ StepWithInfo copy$default(StepWithInfo stepWithInfo, String str, StepStyle stepStyle, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stepWithInfo.id;
            }
            if ((i & 2) != 0) {
                stepStyle = stepWithInfo.style;
            }
            if ((i & 4) != 0) {
                str2 = stepWithInfo.title;
            }
            if ((i & 8) != 0) {
                str3 = stepWithInfo.subtitle;
            }
            if ((i & 16) != 0) {
                str4 = stepWithInfo.cta;
            }
            if ((i & 32) != 0) {
                function0 = stepWithInfo.ctaCallback;
            }
            String str5 = str4;
            Function0 function02 = function0;
            return stepWithInfo.copy(str, stepStyle, str2, str3, str5, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final StepStyle getStyle() {
            return this.style;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component5, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> component6() {
            return this.ctaCallback;
        }

        public final StepWithInfo copy(String id, StepStyle style, String title, String subtitle, String cta, Function0<Unit> ctaCallback) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
            return new StepWithInfo(id, style, title, subtitle, cta, ctaCallback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepWithInfo)) {
                return false;
            }
            StepWithInfo stepWithInfo = (StepWithInfo) other;
            return Intrinsics.areEqual(this.id, stepWithInfo.id) && this.style == stepWithInfo.style && Intrinsics.areEqual(this.title, stepWithInfo.title) && Intrinsics.areEqual(this.subtitle, stepWithInfo.subtitle) && Intrinsics.areEqual(this.cta, stepWithInfo.cta) && Intrinsics.areEqual(this.ctaCallback, stepWithInfo.ctaCallback);
        }

        public int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.style.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.ctaCallback.hashCode();
        }

        public String toString() {
            return "StepWithInfo(id=" + this.id + ", style=" + this.style + ", title=" + this.title + ", subtitle=" + this.subtitle + ", cta=" + this.cta + ", ctaCallback=" + this.ctaCallback + ")";
        }

        public StepWithInfo(String id, StepStyle style, String title, String subtitle, String cta, Function0<Unit> ctaCallback) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
            this.id = id;
            this.style = style;
            this.title = title;
            this.subtitle = subtitle;
            this.cta = cta;
            this.ctaCallback = ctaCallback;
        }

        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> getCtaCallback() {
            return this.ctaCallback;
        }

        public final String getId() {
            return this.id;
        }

        public final StepStyle getStyle() {
            return this.style;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: UiStep.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithOptionList;", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;", "id", "", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "title", RRWebOptionsEvent.EVENT_TAG, "", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiOption;", "alerts", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "getTitle", "getOptions", "()Ljava/util/List;", "getAlerts", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class StepWithOptionList implements UiStep {
        public static final int $stable = 8;
        private final List<String> alerts;
        private final String id;
        private final List<UiOption> options;
        private final StepStyle style;
        private final String title;

        public static /* synthetic */ StepWithOptionList copy$default(StepWithOptionList stepWithOptionList, String str, StepStyle stepStyle, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stepWithOptionList.id;
            }
            if ((i & 2) != 0) {
                stepStyle = stepWithOptionList.style;
            }
            if ((i & 4) != 0) {
                str2 = stepWithOptionList.title;
            }
            if ((i & 8) != 0) {
                list = stepWithOptionList.options;
            }
            if ((i & 16) != 0) {
                list2 = stepWithOptionList.alerts;
            }
            List list3 = list2;
            String str3 = str2;
            return stepWithOptionList.copy(str, stepStyle, str3, list, list3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final StepStyle getStyle() {
            return this.style;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<UiOption> component4() {
            return this.options;
        }

        public final List<String> component5() {
            return this.alerts;
        }

        public final StepWithOptionList copy(String id, StepStyle style, String title, List<UiOption> options, List<String> alerts) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            return new StepWithOptionList(id, style, title, options, alerts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepWithOptionList)) {
                return false;
            }
            StepWithOptionList stepWithOptionList = (StepWithOptionList) other;
            return Intrinsics.areEqual(this.id, stepWithOptionList.id) && this.style == stepWithOptionList.style && Intrinsics.areEqual(this.title, stepWithOptionList.title) && Intrinsics.areEqual(this.options, stepWithOptionList.options) && Intrinsics.areEqual(this.alerts, stepWithOptionList.alerts);
        }

        public int hashCode() {
            int hashCode = ((((((this.id.hashCode() * 31) + this.style.hashCode()) * 31) + this.title.hashCode()) * 31) + this.options.hashCode()) * 31;
            List<String> list = this.alerts;
            return hashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "StepWithOptionList(id=" + this.id + ", style=" + this.style + ", title=" + this.title + ", options=" + this.options + ", alerts=" + this.alerts + ")";
        }

        public StepWithOptionList(String id, StepStyle style, String title, List<UiOption> options, List<String> list) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            this.id = id;
            this.style = style;
            this.title = title;
            this.options = options;
            this.alerts = list;
        }

        public final List<String> getAlerts() {
            return this.alerts;
        }

        public final String getId() {
            return this.id;
        }

        public final List<UiOption> getOptions() {
            return this.options;
        }

        public final StepStyle getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: UiStep.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u00017Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\nHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00068"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary;", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;", "id", "", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "title", "subtitle", "caption", "illustrationRes", "", "features", "", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiFeature;", "pageCommons", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary$PageCommons;", "cta", "ctaCallback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary$PageCommons;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "getTitle", "getSubtitle", "getCaption", "getIllustrationRes", "()I", "getFeatures", "()Ljava/util/List;", "getPageCommons", "()Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary$PageCommons;", "getCta", "getCtaCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "PageCommons", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class StepWithSummary implements UiStep {
        public static final int $stable = 8;
        private final String caption;
        private final String cta;
        private final Function0<Unit> ctaCallback;
        private final List<UiFeature> features;
        private final String id;
        private final int illustrationRes;
        private final PageCommons pageCommons;
        private final StepStyle style;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ StepWithSummary copy$default(StepWithSummary stepWithSummary, String str, StepStyle stepStyle, String str2, String str3, String str4, int i, List list, PageCommons pageCommons, String str5, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stepWithSummary.id;
            }
            if ((i2 & 2) != 0) {
                stepStyle = stepWithSummary.style;
            }
            if ((i2 & 4) != 0) {
                str2 = stepWithSummary.title;
            }
            if ((i2 & 8) != 0) {
                str3 = stepWithSummary.subtitle;
            }
            if ((i2 & 16) != 0) {
                str4 = stepWithSummary.caption;
            }
            if ((i2 & 32) != 0) {
                i = stepWithSummary.illustrationRes;
            }
            if ((i2 & 64) != 0) {
                list = stepWithSummary.features;
            }
            if ((i2 & 128) != 0) {
                pageCommons = stepWithSummary.pageCommons;
            }
            if ((i2 & 256) != 0) {
                str5 = stepWithSummary.cta;
            }
            if ((i2 & 512) != 0) {
                function0 = stepWithSummary.ctaCallback;
            }
            String str6 = str5;
            Function0 function02 = function0;
            List list2 = list;
            PageCommons pageCommons2 = pageCommons;
            String str7 = str4;
            int i3 = i;
            return stepWithSummary.copy(str, stepStyle, str2, str3, str7, i3, list2, pageCommons2, str6, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Function0<Unit> component10() {
            return this.ctaCallback;
        }

        /* renamed from: component2, reason: from getter */
        public final StepStyle getStyle() {
            return this.style;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component5, reason: from getter */
        public final String getCaption() {
            return this.caption;
        }

        /* renamed from: component6, reason: from getter */
        public final int getIllustrationRes() {
            return this.illustrationRes;
        }

        public final List<UiFeature> component7() {
            return this.features;
        }

        /* renamed from: component8, reason: from getter */
        public final PageCommons getPageCommons() {
            return this.pageCommons;
        }

        /* renamed from: component9, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        public final StepWithSummary copy(String id, StepStyle style, String title, String subtitle, String caption, int illustrationRes, List<UiFeature> features, PageCommons pageCommons, String cta, Function0<Unit> ctaCallback) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(features, "features");
            Intrinsics.checkNotNullParameter(pageCommons, "pageCommons");
            return new StepWithSummary(id, style, title, subtitle, caption, illustrationRes, features, pageCommons, cta, ctaCallback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepWithSummary)) {
                return false;
            }
            StepWithSummary stepWithSummary = (StepWithSummary) other;
            return Intrinsics.areEqual(this.id, stepWithSummary.id) && this.style == stepWithSummary.style && Intrinsics.areEqual(this.title, stepWithSummary.title) && Intrinsics.areEqual(this.subtitle, stepWithSummary.subtitle) && Intrinsics.areEqual(this.caption, stepWithSummary.caption) && this.illustrationRes == stepWithSummary.illustrationRes && Intrinsics.areEqual(this.features, stepWithSummary.features) && Intrinsics.areEqual(this.pageCommons, stepWithSummary.pageCommons) && Intrinsics.areEqual(this.cta, stepWithSummary.cta) && Intrinsics.areEqual(this.ctaCallback, stepWithSummary.ctaCallback);
        }

        public int hashCode() {
            int hashCode = ((((this.id.hashCode() * 31) + this.style.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str = this.subtitle;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.caption;
            int hashCode3 = (((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.illustrationRes)) * 31) + this.features.hashCode()) * 31) + this.pageCommons.hashCode()) * 31;
            String str3 = this.cta;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Function0<Unit> function0 = this.ctaCallback;
            return hashCode4 + (function0 != null ? function0.hashCode() : 0);
        }

        public String toString() {
            return "StepWithSummary(id=" + this.id + ", style=" + this.style + ", title=" + this.title + ", subtitle=" + this.subtitle + ", caption=" + this.caption + ", illustrationRes=" + this.illustrationRes + ", features=" + this.features + ", pageCommons=" + this.pageCommons + ", cta=" + this.cta + ", ctaCallback=" + this.ctaCallback + ")";
        }

        public StepWithSummary(String id, StepStyle style, String title, String str, String str2, int i, List<UiFeature> features, PageCommons pageCommons, String str3, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(features, "features");
            Intrinsics.checkNotNullParameter(pageCommons, "pageCommons");
            this.id = id;
            this.style = style;
            this.title = title;
            this.subtitle = str;
            this.caption = str2;
            this.illustrationRes = i;
            this.features = features;
            this.pageCommons = pageCommons;
            this.cta = str3;
            this.ctaCallback = function0;
        }

        public /* synthetic */ StepWithSummary(String str, StepStyle stepStyle, String str2, String str3, String str4, int i, List list, PageCommons pageCommons, String str5, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, stepStyle, str2, str3, str4, i, list, pageCommons, str5, (i2 & 512) != 0 ? null : function0);
        }

        public final String getId() {
            return this.id;
        }

        public final StepStyle getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getCaption() {
            return this.caption;
        }

        public final int getIllustrationRes() {
            return this.illustrationRes;
        }

        public final List<UiFeature> getFeatures() {
            return this.features;
        }

        public final PageCommons getPageCommons() {
            return this.pageCommons;
        }

        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> getCtaCallback() {
            return this.ctaCallback;
        }

        /* compiled from: UiStep.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary$PageCommons;", "", "heading", "", "restartLabel", "restartCta", "restartCallback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getHeading", "()Ljava/lang/String;", "getRestartLabel", "getRestartCta", "getRestartCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PageCommons {
            public static final int $stable = 0;
            private final String heading;
            private final Function0<Unit> restartCallback;
            private final String restartCta;
            private final String restartLabel;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PageCommons copy$default(PageCommons pageCommons, String str, String str2, String str3, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pageCommons.heading;
                }
                if ((i & 2) != 0) {
                    str2 = pageCommons.restartLabel;
                }
                if ((i & 4) != 0) {
                    str3 = pageCommons.restartCta;
                }
                if ((i & 8) != 0) {
                    function0 = pageCommons.restartCallback;
                }
                return pageCommons.copy(str, str2, str3, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final String getHeading() {
                return this.heading;
            }

            /* renamed from: component2, reason: from getter */
            public final String getRestartLabel() {
                return this.restartLabel;
            }

            /* renamed from: component3, reason: from getter */
            public final String getRestartCta() {
                return this.restartCta;
            }

            public final Function0<Unit> component4() {
                return this.restartCallback;
            }

            public final PageCommons copy(String heading, String restartLabel, String restartCta, Function0<Unit> restartCallback) {
                Intrinsics.checkNotNullParameter(heading, "heading");
                Intrinsics.checkNotNullParameter(restartLabel, "restartLabel");
                Intrinsics.checkNotNullParameter(restartCta, "restartCta");
                Intrinsics.checkNotNullParameter(restartCallback, "restartCallback");
                return new PageCommons(heading, restartLabel, restartCta, restartCallback);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PageCommons)) {
                    return false;
                }
                PageCommons pageCommons = (PageCommons) other;
                return Intrinsics.areEqual(this.heading, pageCommons.heading) && Intrinsics.areEqual(this.restartLabel, pageCommons.restartLabel) && Intrinsics.areEqual(this.restartCta, pageCommons.restartCta) && Intrinsics.areEqual(this.restartCallback, pageCommons.restartCallback);
            }

            public int hashCode() {
                return (((((this.heading.hashCode() * 31) + this.restartLabel.hashCode()) * 31) + this.restartCta.hashCode()) * 31) + this.restartCallback.hashCode();
            }

            public String toString() {
                return "PageCommons(heading=" + this.heading + ", restartLabel=" + this.restartLabel + ", restartCta=" + this.restartCta + ", restartCallback=" + this.restartCallback + ")";
            }

            public PageCommons(String heading, String restartLabel, String restartCta, Function0<Unit> restartCallback) {
                Intrinsics.checkNotNullParameter(heading, "heading");
                Intrinsics.checkNotNullParameter(restartLabel, "restartLabel");
                Intrinsics.checkNotNullParameter(restartCta, "restartCta");
                Intrinsics.checkNotNullParameter(restartCallback, "restartCallback");
                this.heading = heading;
                this.restartLabel = restartLabel;
                this.restartCta = restartCta;
                this.restartCallback = restartCallback;
            }

            public final String getHeading() {
                return this.heading;
            }

            public final Function0<Unit> getRestartCallback() {
                return this.restartCallback;
            }

            public final String getRestartCta() {
                return this.restartCta;
            }

            public final String getRestartLabel() {
                return this.restartLabel;
            }
        }
    }
}
