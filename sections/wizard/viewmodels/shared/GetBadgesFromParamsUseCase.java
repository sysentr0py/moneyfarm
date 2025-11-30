package com.moneyfarm.sections.wizard.viewmodels.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.wizard.viewmodels.VMComponentDelegate;
import com.moneyfarm.ui.TagView;
import io.sentry.protocol.Device;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: GetBadgesFromParamsUseCase.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n*\u0004\u0018\u00010\u0007H\u0002J\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0096\u0001R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/shared/GetBadgesFromParamsUseCase;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponentDelegate;", "parentComponent", "<init>", "(Lcom/moneyfarm/sections/wizard/viewmodels/VMComponentDelegate;)V", "styleMapping", "", "", "Lcom/moneyfarm/ui/TagView$Style;", "invoke", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "fromParamsToUiModel", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/wizard/viewmodels/shared/GetBadgesFromParamsUseCase$WizardParamsBadge;", "deserializeBadgesList", "getParam", "", "key", "Companion", "WizardParamsBadge", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class GetBadgesFromParamsUseCase implements VMComponentDelegate {
    private static final String PARAMS_BADGE_LIST_KEY = "badges";
    private static final String TAG_ESG_KEY = "esg";
    private static final String TAG_INFO_KEY = "info";
    private static final String TAG_NEGATIVE_KEY = "negative";
    private static final String TAG_NEUTRAL_KEY = "neutral";
    private static final String TAG_POSITIVE_KEY = "positive";
    private static final String TAG_TIP_KEY = "tip";
    private static final String TAG_WARNING_KEY = "warning";
    private final /* synthetic */ VMComponentDelegate $$delegate_0;
    private final Map<String, TagView.Style> styleMapping;
    public static final int $stable = 8;

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponentDelegate
    public Object getParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.getParam(key);
    }

    public GetBadgesFromParamsUseCase(VMComponentDelegate parentComponent) {
        Intrinsics.checkNotNullParameter(parentComponent, "parentComponent");
        this.$$delegate_0 = parentComponent;
        this.styleMapping = MapsKt.mapOf(TuplesKt.to(TAG_POSITIVE_KEY, TagView.Style.Positive.INSTANCE), TuplesKt.to(TAG_NEGATIVE_KEY, TagView.Style.Negative.INSTANCE), TuplesKt.to(TAG_NEUTRAL_KEY, TagView.Style.Neutral.INSTANCE), TuplesKt.to(TAG_INFO_KEY, TagView.Style.Info.INSTANCE), TuplesKt.to(TAG_WARNING_KEY, TagView.Style.Warning.INSTANCE), TuplesKt.to("esg", TagView.Style.Esg.INSTANCE), TuplesKt.to(TAG_TIP_KEY, TagView.Style.Tip.INSTANCE));
    }

    public final List<UiModelTag> invoke() {
        String str;
        Object m22924constructorimpl;
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        Object param = getParam(PARAMS_BADGE_LIST_KEY);
        if (param == null || (str = Reflection.getOrCreateKotlinClass(param.getClass()).getSimpleName()) == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        String str2 = str;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), param));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = SerializationUtils.INSTANCE.getGson().toJson(param);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        List<WizardParamsBadge> deserializeBadgesList = deserializeBadgesList((String) m22924constructorimpl);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = deserializeBadgesList.iterator();
        while (it.hasNext()) {
            UiModelTag fromParamsToUiModel = fromParamsToUiModel((WizardParamsBadge) it.next());
            if (fromParamsToUiModel != null) {
                arrayList.add(fromParamsToUiModel);
            }
        }
        return arrayList;
    }

    private final UiModelTag fromParamsToUiModel(WizardParamsBadge model) {
        TagView.Style style = this.styleMapping.get(model.getStyle());
        if (style == null) {
            return null;
        }
        return new UiModelTag(MfS.INSTANCE.smithers(model.getTitleKey(), new MfSParam[0]), style, null, null, 12, null);
    }

    private final List<WizardParamsBadge> deserializeBadgesList(String str) {
        Object m22924constructorimpl;
        if (str != null) {
            try {
                SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                Type type = new TypeToken<List<? extends WizardParamsBadge>>() { // from class: com.moneyfarm.sections.wizard.viewmodels.shared.GetBadgesFromParamsUseCase$deserializeBadgesList$lambda$0$$inlined$deserializeWithFallback$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json kotlinxJson = serializationUtils.getKotlinxJson();
                    kotlinxJson.getSerializersModule();
                    m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new ArrayListSerializer(WizardParamsBadge.INSTANCE.serializer()), str));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                if (m22927exceptionOrNullimpl != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "Unknown";
                    }
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                    m22924constructorimpl = fromJson;
                }
                List<WizardParamsBadge> list = (List) m22924constructorimpl;
                if (list != null) {
                    return list;
                }
            } catch (Exception unused) {
                return CollectionsKt.emptyList();
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GetBadgesFromParamsUseCase.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0001¢\u0006\u0002\b\u0019R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/shared/GetBadgesFromParamsUseCase$WizardParamsBadge;", "", "titleKey", "", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitleKey$annotations", "()V", "getTitleKey", "()Ljava/lang/String;", "getStyle$annotations", "getStyle", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final class WizardParamsBadge {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("style")
        private final String style;

        @SerializedName("title")
        private final String titleKey;

        @SerialName("style")
        public static /* synthetic */ void getStyle$annotations() {
        }

        @SerialName("title")
        public static /* synthetic */ void getTitleKey$annotations() {
        }

        /* compiled from: GetBadgesFromParamsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/shared/GetBadgesFromParamsUseCase$WizardParamsBadge$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/shared/GetBadgesFromParamsUseCase$WizardParamsBadge;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<WizardParamsBadge> serializer() {
                return GetBadgesFromParamsUseCase$WizardParamsBadge$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ WizardParamsBadge(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, GetBadgesFromParamsUseCase$WizardParamsBadge$$serializer.INSTANCE.getDescriptor());
            }
            this.titleKey = str;
            this.style = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(WizardParamsBadge self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.titleKey);
            output.encodeStringElement(serialDesc, 1, self.style);
        }

        public WizardParamsBadge(String titleKey, String style) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(style, "style");
            this.titleKey = titleKey;
            this.style = style;
        }

        public final String getTitleKey() {
            return this.titleKey;
        }

        public final String getStyle() {
            return this.style;
        }
    }
}
