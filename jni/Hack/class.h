#ifndef ANDROID_MOD_MENU_HOOK_H
#define ANDROID_MOD_MENU_HOOK_H


// #define Name (uintptr_t) IL2Cpp::Il2CppGetMethodOffset(OBFUSCATE("Assembly-CSharp.dll"), OBFUSCATE("COW.GamePlay"), OBFUSCATE("Player"), OBFUSCATE("get_NickName"), 0)

static void SwapWeapon1(void* player, int POFFNNMOOBM, bool GDKLMFLNNGM) {
    void (*_SwapWeapon1)(void* player, int POFFNNMOOBM, bool GDKLMFLNNGM) = (void (*)(void *, int, bool))getRealOffset(pAddress.swapweapon);
    _SwapWeapon1(player, POFFNNMOOBM, GDKLMFLNNGM);
}

static void *VehicleIAmIn(void *Vehicle) {
    void *(*_VehicleIAmIn)(void *Vehicles) = (void *(*)(void *))getRealOffset(0x139B9E4);
    return _VehicleIAmIn(Vehicle);
}

static bool get_IsPassenger(void * Pass) {
    bool (*_get_IsPassenger)(void * pass) = (bool (*)(void *))getRealOffset(0x13D655C);
    return _get_IsPassenger(Pass);
}

static void Class_ctor(void* instance) {
    void (*_ctor)(void* inst) = (void (*)(void*))getRealOffset(0x6AAF058);
    _ctor(instance);
}


static Vector3 Transform_INTERNAL_GetPosition(void *player)
{
    Vector3 out = Vector3::Zero();
    void (*_Transform_INTERNAL_GetPosition)(void *transform, Vector3 * out) = (void (*)(void *, Vector3 *))getRealOffset(pAddress.Transform_INTERNAL_GetPosition);
    _Transform_INTERNAL_GetPosition(player, &out);
    return out;
}


static void *GetWeaponOnHand1(void *local) {
    void *(*GetWeaponOnHand)(void *local) = (void *(*)(void *))getRealOffset(pAddress.GetWeaponOnHand);
    return GetWeaponOnHand(local);
}
static void StartFiring(void *Player, void *WeaponOnHand) {
    void (*_StartFiring)(void *, void *) = (void (*)(void *, void *))getRealOffset(pAddress.startfiring);
    return _StartFiring(Player, WeaponOnHand);
}


static void StopFire1(void* Player,void* WeaponOnHand){
    void(*_StopFire1)(void*,void*) = (void(*)(void*,void*))getRealOffset(0x1A34A2C);
    return _StopFire1(Player,WeaponOnHand);
}



void* CurrentGameSimulationTimer11()
{
    return ((void* (*)(void *))getRealOffset(pAddress.CurrentGameSimulationTimer11))(NULL);
}

static void *Component_get_transform(void *player)
{
    void *(*_Component_GetTransform)(void *nullo) = (void *(*)(void *))getRealOffset(pAddress.Component_GetTransform);
    return _Component_GetTransform(player);
}

static void *GetLocalPlayer(void* Match) {
    void *(*_GetLocalPlayer)(void *match) = (void *(*)(void *))getRealOffset(pAddress.GetLocalPlayer);
    return _GetLocalPlayer(Match);
}

static void *get_MyPhsXData(void *player) {
    void *(*_get_MyPhsXData)(void *component) = (void *(*)(void *))getRealOffset(pAddress.MyPhsXData);
    return _get_MyPhsXData(player);
}

static void *GetHeadTF(void* player) {
    void *(*_GetHeadTF)(void *_this) = (void *(*)(void *))getRealOffset(pAddress.HeadTF2);
    return _GetHeadTF(player);
}

static void *GetHipTF(void* player) {
    void *(*_GetHipTF)(void *_this) = (void *(*)(void *))getRealOffset(pAddress.HipTF2);
    return _GetHipTF(player);
}

Vector3 GetHipPosition(void* player) {
    return Transform_INTERNAL_GetPosition(Component_get_transform(GetHipTF(player)));
}

Vector3 GetHeadPosition(void* player) {
    return Transform_INTERNAL_GetPosition(Component_get_transform(GetHeadTF(player)));
}

Vector3 CameraMain(void* player) {
    return Transform_INTERNAL_GetPosition(*(void**) ((uint64_t) player + pAddress.MainCameraTransform));
}


static void *get_main() {
    void *(*nget_main)(void *Instance) = (void *(*)(void *))getRealOffset(pAddress.Camera_main);
    return nget_main(nullptr);
}


Vector3 WorldToScreenPoint(Vector3 pos) {
    auto main = get_main();
    if (main) {
        auto Camera_WorldToScreenPoint = (Vector3 (*)(void *, Vector3))getRealOffset(pAddress.WorldToScreenPoint);
        return Camera_WorldToScreenPoint(main, pos);
    }
    return {0, 0, 0};
}


static Vector3 GetForward(void *player) {
    Vector3 (*NGetForward)(void *players) = (Vector3 (*)(void *))getRealOffset(pAddress.get_forward);
    return NGetForward(player);
}
static int GetHp(void *instance) {
    return ((int (*)(void *)) getRealOffset(pAddress.GetHp))(instance);
}

static monoString *U3DStr(const char *str) {
    monoString *(*String_CreateString)(void *_this, const char *str) = (monoString * (*)(void *, const char *))getRealOffset(pAddress.CreateString);
    return String_CreateString(NULL, str);
}

static monoString* get_NickName(void *player) {
    monoString* (*_get_NickName)(void *players) = (monoString * (*)(void *))getRealOffset(pAddress.get_NickName);
    return _get_NickName(player);
}

static monoString *U3DStrFormat(float distance) {
    char buffer[128] = {0};
    sprintf(buffer, " [Meters: %.f ]", distance);
    return U3DStr(buffer);
}

static void *CurrentUIScene() {
    void *(*_CurrentUIScene)(void *nuls) = (void *(*)(void *))getRealOffset(pAddress.CurrentUIScene);
    return _CurrentUIScene(NULL);
}

static void AddTeammateHud(void *player, monoString *nick, monoString *grup) {
    void (*_AddTeammateHud)(void *players, monoString * nicks, monoString * nickss) = (void (*)(void *, monoString *, monoString *))getRealOffset(pAddress.AddTeammateHud);
    void *ui = CurrentUIScene();
    if (ui != NULL) {
        _AddTeammateHud(player, nick, grup);
    }
}

static void set_aim(void *player, Quaternion look) {
    void (*_set_aim)(void *player, Quaternion look) = (void (*)(void *, Quaternion))getRealOffset(pAddress.set_aim);
    _set_aim(player, look);
}

static bool get_IsSighting(void *player) {
    bool (*_get_IsSighting)(void *players) = (bool (*)(void *))getRealOffset(pAddress.get_IsSighting);
    return _get_IsSighting(player);
}
static bool IsFiringPlayer(void *player) {
    bool (*_IsFiringPlayer)(void *players) = (bool (*)(void *))getRealOffset(pAddress.get_IsFiringFromPRI);
    return _IsFiringPlayer(player);
}

static bool get_IsFiring(void *player) {
    bool (*_get_IsFiring)(void *player) = (bool (*)(void *))getRealOffset(pAddress.get_IsFiring);
    return _get_IsFiring(player);
}

static void Transform_set_position(void *player, Vector3 inn)
{
    void (*_Transform_SetPosition)(void *transform, Vector3 in) = (void (*)(void *, Vector3))getRealOffset(pAddress.Transform_SetPosition);
    _Transform_SetPosition(player, inn);
}
static Vector3 Transform_get_forward(void *player)
{
    Vector3 (*_GetForward)(void *players) = (Vector3(*)(void *))getRealOffset(pAddress.get_forward);
    return _GetForward(player);
}

static void SetResolution(int32_t width, int32_t height, int32_t fullscreenMode, int32_t preferredRefreshRate)
{
    void (*_SetResolution)(int32_t width, int32_t height, int32_t fullscreenMode, int32_t preferredRefreshRate) = (void (*)(int32_t,int32_t,int32_t,int32_t))getRealOffset(pAddress.SetResolution);
    return _SetResolution(width,height,fullscreenMode,preferredRefreshRate);
}





static bool get_isVisible(void *player) {
    bool (*Nget_isVisible)(void *players) = (bool (*)(void *))getRealOffset(pAddress.get_isVisible);
    return Nget_isVisible(player);
}

static bool IsLocalTeammate(void *instance) {
    return ((bool (*)(void *)) getRealOffset(pAddress.IsLocalTeammate))(instance);
}

static void *Curent_Match() {
    void *(*_Curent_Match) (void *nuls) = (void *(*)(void *))getRealOffset(pAddress.Curent_Match);
    return _Curent_Match(NULL);
}

static bool get_IsCatapultFalling(void *m_catapult){
    bool (*_get_IsCatapultFalling)(void *m_local) = (bool (*)(void *))getRealOffset(pAddress.get_IsCatapultFalling);
    return _get_IsCatapultFalling(m_catapult);
}

static void *OnStopCatapultFalling(void* m_Match) {
    void *(*_OnStopCatapultFalling)(void *match) = (void *(*)(void *))getRealOffset(pAddress.OnStopCatapultFalling);
    return _OnStopCatapultFalling(m_Match);
}

static void *Camera_main() {
    void *(*_Camera_main)(void *nuls) = (void *(*)(void *))getRealOffset(pAddress.Camera_main);
    return _Camera_main(nullptr);
}

static Vector3 CameraPosition(void *player)
{
    return Transform_INTERNAL_GetPosition(Component_get_transform(get_main()));
}
void* TransformNode(void *_this)
{
    return ((void* (*)(void *))getRealOffset(pAddress.TransformNode))(_this);
}

static void *Current_Local_Player() {
    void *(*_Local_Player)(void *players) = (void *(*)(void *))getRealOffset(pAddress.Current_Local_Player);
    return _Local_Player(NULL);
}

static bool IsStreamerVisible(void *player) {
    bool (*_IsStreamerVisible)(void *players) = (bool (*)(void *))getRealOffset(pAddress.get_isVisibleMoita);
    return _IsStreamerVisible(player);
}
static void *IsDieing(void *player) {
    void *(*_IsDieing)(void *players) = (void *(*)(void *))getRealOffset(pAddress.get_IsDieing);
    return _IsDieing(player);
}

char get_Chars(monoString *str, int index){
    char (*_get_Chars)(monoString *str, int index) = (char (*)(monoString *, int))getRealOffset(0x67D1C08);
    return _get_Chars(str, index);
}

void *get_HeadCollider(void *pthis)
{
    return ((void* (*)(void *))getRealOffset(pAddress.get_HeadCollider))(pthis);
}

void *get_gameObject(void *Pthis)
{
    return ((void* (*)(void *))getRealOffset(pAddress.get_gameObject))(Pthis);
}
static bool Physics_Raycast(Vector3 camLocation, Vector3 headLocation, unsigned int LayerID, void* collider) {
    bool (*_Physics_Raycast)(Vector3 camLocation, Vector3 headLocation, unsigned int LayerID, void* collider) = (bool(*)(Vector3, Vector3, unsigned int, void*))getRealOffset(pAddress.Physics_Raycast);
    return _Physics_Raycast(camLocation, headLocation, LayerID, collider);
}

static void spofNick(void *players) {
    void (*_spof_nick)(void *player, monoString *nick) = (void (*)(void *, monoString *))getRealOffset(pAddress.spofNick);
    _spof_nick(players, U3DStr(("[ff0000][B][C]KANISHK CHEAT")));

}

static void spofNickOnlyLocal() {
    void* player = Current_Local_Player();
    if (player != nullptr) {
        void (*_spof_nick)(void *player, monoString *nick) = (void (*)(void *, monoString *))getRealOffset(pAddress.spofNick);
        _spof_nick(player, U3DStr("[ff0000][B][C]KANISHK CHEAT"));  // Red, bold name
    }
}



static float get_Range1(void *pthis)
{
    return ((float (*)(void *))getRealOffset(pAddress.get_Range1))(pthis);
}
bool isEnemyInRangeWeapon1(void *player, void *enemy, void* weapon)
{
    if (player != nullptr && enemy != nullptr && weapon != nullptr)
    {
        void *HeadTF = TransformNode(*(void **) ((uint64_t) enemy + pAddress.HeadTF));
        void *HeadTF2 = TransformNode(*(void **) ((uint64_t) player + pAddress.HeadTF));
        Vector3 EnemyHeadPosition = Transform_INTERNAL_GetPosition(HeadTF);
        Vector3 PlayerHeadPosition = Transform_INTERNAL_GetPosition(HeadTF2);
        float distance = Vector3::Distance(PlayerHeadPosition, EnemyHeadPosition);
        float range = get_Range1(weapon);

        if (distance <= range) {
            return true;
        }
    }
    return false;
}

bool isVisible_Aimbot(void * player)
{
    void *hitObj = NULL;
    void *HeadTF = TransformNode(*(void **) ((uint64_t) player + pAddress.HeadTF));
    Vector3 EnemyHeadPosition = Transform_INTERNAL_GetPosition(HeadTF);
    Vector3 LocalPlayerPos = CameraPosition(Current_Local_Player());
    return !Physics_Raycast(LocalPlayerPos, EnemyHeadPosition,12, &hitObj);

}







static void set_esp2(void *imo, Vector3 x, Vector3 y) {
    void (*_set_esp2)(void *imo, Vector3 X, Vector3 Y) = (void (*)(void *, Vector3, Vector3))getRealOffset(pAddress.CurrentUIScene);
    _set_esp2(imo, x, y);
}



static void* GetSimulationTimer()
{
    return ((void* (*)())getRealOffset(pAddress.CurrentGameSimulationTimer11))();
}

short GetWeaponIDFromEntity1(void* entity)
{
    uintptr_t gundata = *(uintptr_t*)((uintptr_t)entity + pAddress.Player_Data); // Player_Data
    if (!gundata) return 0;

    uintptr_t poolObj = *(uintptr_t*)(gundata + 0x8);
    if (!poolObj) return 0;

    uintptr_t pool = *(uintptr_t*)(poolObj + 0x20);
    if (!pool) return 0;

    short gunId = *(short*)(pool + 0x10);
    return gunId;
}






#endif
