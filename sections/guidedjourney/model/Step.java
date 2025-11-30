package com.moneyfarm.sections.guidedjourney.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.guidedjourney.shared.Icon;
import com.moneyfarm.sections.guidedjourney.shared.Illustration;
import com.moneyfarm.sections.guidedjourney.shared.Parameter;
import com.moneyfarm.sections.guidedjourney.shared.Parameter$$serializer;
import com.moneyfarm.sections.guidedjourney.shared.StepStyle;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Step.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 R2\u00020\u0001:\u0004OPQRB\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015B\u0099\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0003J\u001d\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n\u0018\u00010\u000fHÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0095\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\u0017HÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001J%\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MH\u0001¢\u0006\u0002\bNR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010&R$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010)R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u001c\u001a\u0004\b+\u0010)R0\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010.R$\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010)R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u001c\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006S"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/model/Step;", "", "id", "", "trackingId", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "illustration", "Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;", RRWebOptionsEvent.EVENT_TAG, "", "Lcom/moneyfarm/sections/guidedjourney/model/Option;", "featureIcons", "Lcom/moneyfarm/sections/guidedjourney/shared/Icon;", "featureParams", "", "Lcom/moneyfarm/sections/guidedjourney/shared/Parameter;", "alertIds", "cta", "Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getTrackingId$annotations", "getTrackingId", "getStyle$annotations", "getStyle", "()Lcom/moneyfarm/sections/guidedjourney/shared/StepStyle;", "getIllustration$annotations", "getIllustration", "()Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;", "getOptions$annotations", "getOptions", "()Ljava/util/List;", "getFeatureIcons$annotations", "getFeatureIcons", "getFeatureParams$annotations", "getFeatureParams", "()Ljava/util/Map;", "getAlertIds$annotations", "getAlertIds", "getCta$annotations", "getCta", "()Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta;", "goal", "Lcom/moneyfarm/sections/guidedjourney/model/Step$Goal;", "getGoal", "()Lcom/moneyfarm/sections/guidedjourney/model/Step$Goal;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "Cta", "Goal", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final /* data */ class Step {

    @SerializedName("alertIds")
    private final List<String> alertIds;

    @SerializedName("cta")
    private final Cta cta;

    @SerializedName("featureIcons")
    private final List<Icon> featureIcons;

    @SerializedName("featureParams")
    private final Map<String, List<Parameter>> featureParams;

    @SerializedName("id")
    private final String id;

    @SerializedName("illustration")
    private final Illustration illustration;

    @SerializedName(RRWebOptionsEvent.EVENT_TAG)
    private final List<Option> options;

    @SerializedName("style")
    private final StepStyle style;

    @SerializedName("trackingId")
    private final String trackingId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.model.Step$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Step._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.model.Step$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Step._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.model.Step$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = Step._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.model.Step$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = Step._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.model.Step$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = Step._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.model.Step$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = Step._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return StepStyle.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return Illustration.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(Option$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(Icon.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, new ArrayListSerializer(Parameter$$serializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    public static /* synthetic */ Step copy$default(Step step, String str, String str2, StepStyle stepStyle, Illustration illustration, List list, List list2, Map map, List list3, Cta cta, int i, Object obj) {
        if ((i & 1) != 0) {
            str = step.id;
        }
        if ((i & 2) != 0) {
            str2 = step.trackingId;
        }
        if ((i & 4) != 0) {
            stepStyle = step.style;
        }
        if ((i & 8) != 0) {
            illustration = step.illustration;
        }
        if ((i & 16) != 0) {
            list = step.options;
        }
        if ((i & 32) != 0) {
            list2 = step.featureIcons;
        }
        if ((i & 64) != 0) {
            map = step.featureParams;
        }
        if ((i & 128) != 0) {
            list3 = step.alertIds;
        }
        if ((i & 256) != 0) {
            cta = step.cta;
        }
        List list4 = list3;
        Cta cta2 = cta;
        List list5 = list2;
        Map map2 = map;
        List list6 = list;
        StepStyle stepStyle2 = stepStyle;
        return step.copy(str, str2, stepStyle2, illustration, list6, list5, map2, list4, cta2);
    }

    @SerialName("alertIds")
    public static /* synthetic */ void getAlertIds$annotations() {
    }

    @SerialName("cta")
    public static /* synthetic */ void getCta$annotations() {
    }

    @SerialName("featureIcons")
    public static /* synthetic */ void getFeatureIcons$annotations() {
    }

    @SerialName("featureParams")
    public static /* synthetic */ void getFeatureParams$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("illustration")
    public static /* synthetic */ void getIllustration$annotations() {
    }

    @SerialName(RRWebOptionsEvent.EVENT_TAG)
    public static /* synthetic */ void getOptions$annotations() {
    }

    @SerialName("style")
    public static /* synthetic */ void getStyle$annotations() {
    }

    @SerialName("trackingId")
    public static /* synthetic */ void getTrackingId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* renamed from: component3, reason: from getter */
    public final StepStyle getStyle() {
        return this.style;
    }

    /* renamed from: component4, reason: from getter */
    public final Illustration getIllustration() {
        return this.illustration;
    }

    public final List<Option> component5() {
        return this.options;
    }

    public final List<Icon> component6() {
        return this.featureIcons;
    }

    public final Map<String, List<Parameter>> component7() {
        return this.featureParams;
    }

    public final List<String> component8() {
        return this.alertIds;
    }

    /* renamed from: component9, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    public final Step copy(String id, String trackingId, StepStyle style, Illustration illustration, List<Option> options, List<? extends Icon> featureIcons, Map<String, ? extends List<Parameter>> featureParams, List<String> alertIds, Cta cta) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(style, "style");
        return new Step(id, trackingId, style, illustration, options, featureIcons, featureParams, alertIds, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Step)) {
            return false;
        }
        Step step = (Step) other;
        return Intrinsics.areEqual(this.id, step.id) && Intrinsics.areEqual(this.trackingId, step.trackingId) && this.style == step.style && this.illustration == step.illustration && Intrinsics.areEqual(this.options, step.options) && Intrinsics.areEqual(this.featureIcons, step.featureIcons) && Intrinsics.areEqual(this.featureParams, step.featureParams) && Intrinsics.areEqual(this.alertIds, step.alertIds) && Intrinsics.areEqual(this.cta, step.cta);
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.trackingId;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.style.hashCode()) * 31;
        Illustration illustration = this.illustration;
        int hashCode3 = (hashCode2 + (illustration == null ? 0 : illustration.hashCode())) * 31;
        List<Option> list = this.options;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Icon> list2 = this.featureIcons;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, List<Parameter>> map = this.featureParams;
        int hashCode6 = (hashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list3 = this.alertIds;
        int hashCode7 = (hashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Cta cta = this.cta;
        return hashCode7 + (cta != null ? cta.hashCode() : 0);
    }

    public String toString() {
        return "Step(id=" + this.id + ", trackingId=" + this.trackingId + ", style=" + this.style + ", illustration=" + this.illustration + ", options=" + this.options + ", featureIcons=" + this.featureIcons + ", featureParams=" + this.featureParams + ", alertIds=" + this.alertIds + ", cta=" + this.cta + ")";
    }

    /* compiled from: Step.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/model/Step$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/guidedjourney/model/Step;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Step> serializer() {
            return Step$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Step(int i, String str, String str2, StepStyle stepStyle, Illustration illustration, List list, List list2, Map map, List list3, Cta cta, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & 511)) {
            PluginExceptionsKt.throwMissingFieldException(i, 511, Step$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.trackingId = str2;
        this.style = stepStyle;
        this.illustration = illustration;
        this.options = list;
        this.featureIcons = list2;
        this.featureParams = map;
        this.alertIds = list3;
        this.cta = cta;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_playStoreRelease(Step self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.trackingId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.style);
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.illustration);
        output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.options);
        output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.featureIcons);
        output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.featureParams);
        output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.alertIds);
        output.encodeNullableSerializableElement(serialDesc, 8, Step$Cta$$serializer.INSTANCE, self.cta);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Step(String id, String str, StepStyle style, Illustration illustration, List<Option> list, List<? extends Icon> list2, Map<String, ? extends List<Parameter>> map, List<String> list3, Cta cta) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(style, "style");
        this.id = id;
        this.trackingId = str;
        this.style = style;
        this.illustration = illustration;
        this.options = list;
        this.featureIcons = list2;
        this.featureParams = map;
        this.alertIds = list3;
        this.cta = cta;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public final StepStyle getStyle() {
        return this.style;
    }

    public final Illustration getIllustration() {
        return this.illustration;
    }

    public final List<Option> getOptions() {
        return this.options;
    }

    public final List<Icon> getFeatureIcons() {
        return this.featureIcons;
    }

    public final Map<String, List<Parameter>> getFeatureParams() {
        return this.featureParams;
    }

    public final List<String> getAlertIds() {
        return this.alertIds;
    }

    public final Cta getCta() {
        return this.cta;
    }

    /* compiled from: Step.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta;", "", "id", "", TypedValues.AttributesType.S_TARGET, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getTarget$annotations", "getTarget", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Cta {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("id")
        private final String id;

        @SerializedName(TypedValues.AttributesType.S_TARGET)
        private final String target;

        public static /* synthetic */ Cta copy$default(Cta cta, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cta.id;
            }
            if ((i & 2) != 0) {
                str2 = cta.target;
            }
            return cta.copy(str, str2);
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName(TypedValues.AttributesType.S_TARGET)
        public static /* synthetic */ void getTarget$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        public final Cta copy(String id, String target) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(target, "target");
            return new Cta(id, target);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cta)) {
                return false;
            }
            Cta cta = (Cta) other;
            return Intrinsics.areEqual(this.id, cta.id) && Intrinsics.areEqual(this.target, cta.target);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.target.hashCode();
        }

        public String toString() {
            return "Cta(id=" + this.id + ", target=" + this.target + ")";
        }

        /* compiled from: Step.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/guidedjourney/model/Step$Cta;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Cta> serializer() {
                return Step$Cta$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Cta(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, Step$Cta$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.target = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Cta self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeStringElement(serialDesc, 1, self.target);
        }

        public Cta(String id, String target) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(target, "target");
            this.id = id;
            this.target = target;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTarget() {
            return this.target;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Step.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/model/Step$Goal;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GiaCash", "GiaManaged", "GiaShareInvesting", "IsaCash", "IsaCashNew", "IsaManaged", "IsaShareInvesting", "Jisa", "LifeInsurance", "Pip", "Sipp", "SippTransfer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Goal implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Goal[] $VALUES;
        public static final Goal GiaCash = new Goal("GiaCash", 0, "product.gia-cash");
        public static final Goal GiaManaged = new Goal("GiaManaged", 1, "product.gia-managed");
        public static final Goal GiaShareInvesting = new Goal("GiaShareInvesting", 2, "product.gia-shareInvesting");
        public static final Goal IsaCash = new Goal("IsaCash", 3, "product.isa-cash");
        public static final Goal IsaCashNew = new Goal("IsaCashNew", 4, "product.isa-cash-new");
        public static final Goal IsaManaged = new Goal("IsaManaged", 5, "product.isa-managed");
        public static final Goal IsaShareInvesting = new Goal("IsaShareInvesting", 6, "product.isa-shareInvesting");
        public static final Goal Jisa = new Goal("Jisa", 7, "product.jisa");
        public static final Goal LifeInsurance = new Goal("LifeInsurance", 8, "product.life-insurance");
        public static final Goal Pip = new Goal("Pip", 9, "product.pip");
        public static final Goal Sipp = new Goal("Sipp", 10, "product.sipp");
        public static final Goal SippTransfer = new Goal("SippTransfer", 11, "product.sipp-transfer");
        private final String key;

        private static final /* synthetic */ Goal[] $values() {
            return new Goal[]{GiaCash, GiaManaged, GiaShareInvesting, IsaCash, IsaCashNew, IsaManaged, IsaShareInvesting, Jisa, LifeInsurance, Pip, Sipp, SippTransfer};
        }

        public static EnumEntries<Goal> getEntries() {
            return $ENTRIES;
        }

        public static Goal valueOf(String str) {
            return (Goal) Enum.valueOf(Goal.class, str);
        }

        public static Goal[] values() {
            return (Goal[]) $VALUES.clone();
        }

        private Goal(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Goal[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final Goal getGoal() {
        Goal goal;
        String str = this.id;
        Goal[] values = Goal.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                goal = null;
                break;
            }
            goal = values[i];
            Goal goal2 = goal;
            if (str != null && StringsKt.equals(str, goal2.getKey(), true)) {
                break;
            }
            i++;
        }
        return goal;
    }
}
