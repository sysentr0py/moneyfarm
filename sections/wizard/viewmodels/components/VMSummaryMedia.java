package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.WizardResourceImage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.Summary;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMSummaryMedia.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryMedia;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "media", "Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "getMedia", "()Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "summary", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/Summary;", "getSummary", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/Summary;", "summary$delegate", "Lkotlin/Lazy;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMSummaryMedia extends VMComponent {
    public static final int $stable = 8;

    /* renamed from: summary$delegate, reason: from kotlin metadata */
    private final Lazy summary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMSummaryMedia(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.summary = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryMedia$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Summary summary_delegate$lambda$1;
                summary_delegate$lambda$1 = VMSummaryMedia.summary_delegate$lambda$1(VMSummaryMedia.this);
                return summary_delegate$lambda$1;
            }
        });
    }

    public final WizardResourceImage getMedia() {
        Object param = getParam("optionId");
        return getResourceImage(param instanceof String ? (String) param : null);
    }

    public final Summary getSummary() {
        return (Summary) this.summary.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Summary summary_delegate$lambda$1(VMSummaryMedia vMSummaryMedia) {
        String str;
        Object obj;
        Object obj2;
        Object m22924constructorimpl;
        try {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            Object param = vMSummaryMedia.getParam("summary");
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
            Type type = new TypeToken<Summary>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryMedia$summary_delegate$lambda$1$lambda$0$$inlined$deserializeWithFallback$1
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
}
