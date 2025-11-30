package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.shared.GetBadgesFromParamsUseCase;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.protocol.Message;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMStepChoice.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\u0018\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011H\u0007J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011J\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMStepChoice;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "getBadgesFromParamsUseCase", "Lcom/moneyfarm/sections/wizard/viewmodels/shared/GetBadgesFromParamsUseCase;", "subtitle", "optionId", "next", "", "", AnalyticsPropertyKeys.STEP, "url", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", Message.JsonKeys.PARAMS, "events", "", "Lcom/moneyfarm/data/legacy/WizardEvent;", VMStepChoice.PARAMS_BADGE_KEY, "badges", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMStepChoice extends VMComponent {
    private static final String PARAMS_BADGE_KEY = "badge";
    private final GetBadgesFromParamsUseCase getBadgesFromParamsUseCase;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMStepChoice(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.getBadgesFromParamsUseCase = new GetBadgesFromParamsUseCase(this);
    }

    public final String subtitle() {
        Object param = getParam("subtitle");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final String optionId() {
        Object param = getParam("optionId");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final Map<String, Object> next() {
        Object param = getParam("next");
        if (param instanceof Map) {
            return (Map) param;
        }
        return null;
    }

    public final String step() {
        Map<String, Object> next = next();
        Object obj = next != null ? next.get(AnalyticsPropertyKeys.STEP) : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String url() {
        Map<String, Object> next = next();
        Object obj = next != null ? next.get("url") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final Wizard.ParamsStrategy paramsStrategy() {
        Map<String, Object> next = next();
        Wizard.ParamsStrategy paramsStrategy = null;
        Object obj = next != null ? next.get("paramsStrategy") : null;
        String str = obj instanceof String ? (String) obj : null;
        Wizard.ParamsStrategy[] values = Wizard.ParamsStrategy.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Wizard.ParamsStrategy paramsStrategy2 = values[i];
            Wizard.ParamsStrategy paramsStrategy3 = paramsStrategy2;
            if (str != null && StringsKt.equals(str, paramsStrategy3.getKey(), true)) {
                paramsStrategy = paramsStrategy2;
                break;
            }
            i++;
        }
        return paramsStrategy;
    }

    public final Map<String, Object> params() {
        Map<String, Object> next = next();
        Object obj = next != null ? next.get(Message.JsonKeys.PARAMS) : null;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final List<WizardEvent> events() {
        Object obj;
        Object m22924constructorimpl;
        Map<String, Object> next = next();
        Object obj2 = next != null ? next.get("events") : null;
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list == null) {
            return null;
        }
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        String simpleName = Reflection.getOrCreateKotlinClass(list.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = AbstractJsonLexerKt.NULL;
        }
        String str = simpleName;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            obj = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(new ArrayListSerializer(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))))), list));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            obj = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(obj);
        Object obj3 = obj;
        if (m22927exceptionOrNullimpl != null) {
            Object json = SerializationUtils.INSTANCE.getGson().toJson(list);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            obj3 = json;
        }
        String str2 = (String) obj3;
        Type type = new TypeToken<List<? extends WizardEvent>>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMStepChoice$events$lambda$1$lambda$0$$inlined$deserializeWithFallback$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Json kotlinxJson2 = serializationUtils.getKotlinxJson();
            kotlinxJson2.getSerializersModule();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(BuiltinSerializersKt.getNullable(new ArrayListSerializer(BuiltinSerializersKt.getNullable(WizardEvent.INSTANCE.serializer()))), str2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl2 != null) {
            Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str2, type);
            SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
            SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
            String simpleName2 = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
            if (simpleName2 == null) {
                simpleName2 = "Unknown";
            }
            SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName2, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
            m22924constructorimpl = fromJson;
        }
        return (List) m22924constructorimpl;
    }

    public final String badge() {
        Object param = getParam(PARAMS_BADGE_KEY);
        String str = param instanceof String ? (String) param : null;
        if (str != null) {
            String str2 = str;
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            String str3 = str2;
            if (str3 != null) {
                return MfS.INSTANCE.smithers(str3, new MfSParam[0]);
            }
        }
        return null;
    }

    public final List<UiModelTag> badges() {
        return this.getBadgesFromParamsUseCase.invoke();
    }
}
