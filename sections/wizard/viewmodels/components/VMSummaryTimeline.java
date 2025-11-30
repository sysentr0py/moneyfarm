package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.Summary;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMSummaryTimeline.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "summary", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/Summary;", "getSummary", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/Summary;", "summary$delegate", "Lkotlin/Lazy;", "timeline", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline$Timeline;", "getTimeline", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline$Timeline;", "timeline$delegate", "Timeline", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMSummaryTimeline extends VMComponent {
    public static final int $stable = 8;

    /* renamed from: summary$delegate, reason: from kotlin metadata */
    private final Lazy summary;

    /* renamed from: timeline$delegate, reason: from kotlin metadata */
    private final Lazy timeline;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMSummaryTimeline(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.summary = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Summary summary_delegate$lambda$1;
                summary_delegate$lambda$1 = VMSummaryTimeline.summary_delegate$lambda$1(VMSummaryTimeline.this);
                return summary_delegate$lambda$1;
            }
        });
        this.timeline = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                VMSummaryTimeline.Timeline timeline_delegate$lambda$3;
                timeline_delegate$lambda$3 = VMSummaryTimeline.timeline_delegate$lambda$3(VMSummaryTimeline.this);
                return timeline_delegate$lambda$3;
            }
        });
    }

    /* compiled from: VMSummaryTimeline.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR,\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline$Timeline;", "", "<init>", "()V", "mTitle", "", "getMTitle$annotations", "getMTitle", "()Ljava/lang/String;", "setMTitle", "(Ljava/lang/String;)V", "title", "getTitle", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline$Timeline$Entry;", "getEntries$annotations", "getEntries", "()Ljava/util/List;", "setEntries", "(Ljava/util/List;)V", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Timeline {
        public static final int $stable = 8;

        @SerializedName(RemoteConfigConstants.ResponseFieldKey.ENTRIES)
        private List<Entry> entries;

        @SerializedName("title")
        private String mTitle;

        @SerialName(RemoteConfigConstants.ResponseFieldKey.ENTRIES)
        public static /* synthetic */ void getEntries$annotations() {
        }

        @SerialName("title")
        public static /* synthetic */ void getMTitle$annotations() {
        }

        public final String getMTitle() {
            return this.mTitle;
        }

        public final void setMTitle(String str) {
            this.mTitle = str;
        }

        public final String getTitle() {
            return MfS.INSTANCE.smithers(this.mTitle, new MfSParam[0]);
        }

        public final List<Entry> getEntries() {
            return this.entries;
        }

        public final void setEntries(List<Entry> list) {
            this.entries = list;
        }

        /* compiled from: VMSummaryTimeline.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR&\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR&\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline$Timeline$Entry;", "", "<init>", "()V", "mHeader", "", "getMHeader$annotations", "getMHeader", "()Ljava/lang/String;", "setMHeader", "(Ljava/lang/String;)V", "header", "getHeader", "mTitle", "getMTitle$annotations", "getMTitle", "setMTitle", "title", "getTitle", "mSubtitle", "getMSubtitle$annotations", "getMSubtitle", "setMSubtitle", "subtitle", "getSubtitle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Entry {
            public static final int $stable = 8;

            @SerializedName("header")
            private String mHeader;

            @SerializedName("subtitle")
            private String mSubtitle;

            @SerializedName("title")
            private String mTitle;

            @SerialName("header")
            public static /* synthetic */ void getMHeader$annotations() {
            }

            @SerialName("subtitle")
            public static /* synthetic */ void getMSubtitle$annotations() {
            }

            @SerialName("title")
            public static /* synthetic */ void getMTitle$annotations() {
            }

            public final String getMHeader() {
                return this.mHeader;
            }

            public final void setMHeader(String str) {
                this.mHeader = str;
            }

            public final String getHeader() {
                return MfS.INSTANCE.smithers(this.mHeader, new MfSParam[0]);
            }

            public final String getMTitle() {
                return this.mTitle;
            }

            public final void setMTitle(String str) {
                this.mTitle = str;
            }

            public final String getTitle() {
                return MfS.INSTANCE.smithers(this.mTitle, new MfSParam[0]);
            }

            public final String getMSubtitle() {
                return this.mSubtitle;
            }

            public final void setMSubtitle(String str) {
                this.mSubtitle = str;
            }

            public final String getSubtitle() {
                return MfS.INSTANCE.smithers(this.mSubtitle, new MfSParam[0]);
            }
        }
    }

    public final Summary getSummary() {
        return (Summary) this.summary.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Summary summary_delegate$lambda$1(VMSummaryTimeline vMSummaryTimeline) {
        String str;
        Object obj;
        Object obj2;
        Object m22924constructorimpl;
        try {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            Object param = vMSummaryTimeline.getParam("summary");
            if (param == null || (str = Reflection.getOrCreateKotlinClass(param.getClass()).getSimpleName()) == null) {
                str = AbstractJsonLexerKt.NULL;
            }
            String str2 = str;
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                obj = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), param));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                obj = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(obj);
            if (m22927exceptionOrNullimpl == null) {
                obj2 = obj;
            } else {
                Object json = SerializationUtils.INSTANCE.getGson().toJson(param);
                SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
                Intrinsics.checkNotNullExpressionValue(json, "also(...)");
                obj2 = json;
            }
            String str3 = (String) obj2;
            Type type = new TypeToken<Summary>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline$summary_delegate$lambda$1$lambda$0$$inlined$deserializeWithFallback$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Json kotlinxJson2 = serializationUtils.getKotlinxJson();
                kotlinxJson2.getSerializersModule();
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(Summary.INSTANCE.serializer(), str3));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl2 != null) {
                Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str3, type);
                SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                String simpleName = Reflection.getOrCreateKotlinClass(Summary.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "Unknown";
                }
                SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
                m22924constructorimpl = fromJson;
            }
            return (Summary) m22924constructorimpl;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Timeline getTimeline() {
        return (Timeline) this.timeline.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Timeline timeline_delegate$lambda$3(VMSummaryTimeline vMSummaryTimeline) {
        String str;
        Object obj;
        Object obj2;
        Object m22924constructorimpl;
        try {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            Object param = vMSummaryTimeline.getParam("timeline");
            if (param == null || (str = Reflection.getOrCreateKotlinClass(param.getClass()).getSimpleName()) == null) {
                str = AbstractJsonLexerKt.NULL;
            }
            String str2 = str;
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                obj = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), param));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                obj = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(obj);
            if (m22927exceptionOrNullimpl == null) {
                obj2 = obj;
            } else {
                Object json = SerializationUtils.INSTANCE.getGson().toJson(param);
                SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
                Intrinsics.checkNotNullExpressionValue(json, "also(...)");
                obj2 = json;
            }
            String str3 = (String) obj2;
            Type type = new TypeToken<Timeline>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline$timeline_delegate$lambda$3$lambda$2$$inlined$deserializeWithFallback$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Json kotlinxJson2 = serializationUtils.getKotlinxJson();
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(SerializersKt.noCompiledSerializer(kotlinxJson2.getSerializersModule(), Reflection.getOrCreateKotlinClass(Timeline.class)), str3));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl2 != null) {
                Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str3, type);
                SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                String simpleName = Reflection.getOrCreateKotlinClass(Timeline.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "Unknown";
                }
                SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
                m22924constructorimpl = fromJson;
            }
            return (Timeline) m22924constructorimpl;
        } catch (Exception unused) {
            return null;
        }
    }
}
